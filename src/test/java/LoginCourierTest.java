import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.HashMap;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class LoginCourierTest {

    static Stream<Arguments> loginDataSet() {

        GenerateData dataSet = new GenerateData();
        HashMap<String, String> courier = dataSet.getCreatedCourier();
        String login = courier.get("login");
        String password = courier.get("password");

        return Stream.of(
                Arguments.of(new ModelCourier(login, password),200,"true"),
                Arguments.of(new ModelCourier("only_login"), 400, "Недостаточно данных для входа"),
                Arguments.of(new ModelCourier(login, ""), 400, "Недостаточно данных для входа"),
                Arguments.of(new ModelCourier("", password), 400, "Недостаточно данных для входа"),
                Arguments.of(new ModelCourier("error_login", "error_password"), 404, "Учетная запись не найдена"),
                Arguments.of(new ModelCourier(login, "error_password"), 404, "Учетная запись не найдена"),
                Arguments.of(new ModelCourier("error_login", password), 404, "Учетная запись не найдена")
        );
    }

    @ParameterizedTest
    @MethodSource("loginDataSet")
    void loginCourier(ModelCourier newCourier, int codeExpected, String messageExpected) {
        CourierApi courierApi = new CourierApi();

        ValidatableResponse response = courierApi.loginCourier(newCourier);
        assertEquals(codeExpected, response.extract().statusCode());
        if (codeExpected == 200) {
            String courierId = response.extract().jsonPath().getString("id");
            assertNotNull(courierId);
        } else {
            String message = response.extract().jsonPath().getString("message");
            assertEquals(messageExpected, message);
        }
    }
}
