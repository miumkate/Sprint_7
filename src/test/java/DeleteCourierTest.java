import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
public class DeleteCourierTest {

    @Test
    @DisplayName("Успешное удаление курьера")
    public void deleteCourier() {
        PrepareCourier courierId = new PrepareCourier();
        String id = courierId.getCourierId();

        CourierApi courierApi = new CourierApi();
        ValidatableResponse response =  courierApi.deleteCourier(id);

        assertEquals(200,response.extract().statusCode());
        String courierOk = response.extract().jsonPath().getString("ok");
        assertEquals("true",courierOk);
    }
}