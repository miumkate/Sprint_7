import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.HashMap;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CreateCourierTest {

    static Stream<Arguments> createCourierDataSet() {
        GenerateData generateData = new GenerateData();
        String salt = generateData.getRandomDataSalt();
        String login = "kate_po_" + salt;
        String password = "katepo" + salt;

        HashMap<String, String> courier = generateData.getCreatedCourier();
        String loginCreated = courier.get("login");
        String passwordCreated = courier.get("password");
        String nameCreated = courier.get("firstName");

        return Stream.of(
                Arguments.of(new ModelCourier(login,password,"Katerine Po"),201,"true"),
                Arguments.of(new ModelCourier(loginCreated, passwordCreated,nameCreated),409,"Этот логин уже используется. Попробуйте другой."),
                Arguments.of(new ModelCourier(login,""),400,"Недостаточно данных для создания учетной записи"),
                Arguments.of(new ModelCourier(login),400,"Недостаточно данных для создания учетной записи")
        );
    }

    @ParameterizedTest
    @MethodSource("createCourierDataSet")
    @DisplayName("Cоздание курьера")
    public void createCourier(ModelCourier courier, int codeExpected, String message) {
        String messageExpected;

        CourierApi courierApi = new CourierApi();
        ValidatableResponse response = courierApi.createCourier(courier);

        int code = response.extract().statusCode();
        assertEquals(codeExpected, code);

        if (code == 201){
            messageExpected = response.extract().jsonPath().getString("ok");
            assertEquals(message,messageExpected);

            CleanupCourier cleanupCourier = new CleanupCourier();
            cleanupCourier.doCleanUp(courier);
        }
        else{
            messageExpected = response.extract().jsonPath().getString("message");
            assertEquals(message,messageExpected);
        }
    }
}