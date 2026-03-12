import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.Assertions;

public class CleanupCourier {

    public void doCleanUp(ModelCourier courier){
        CourierApi courierApi = new CourierApi();
        ModelCourier newCourier = new ModelCourier(courier.getLogin(),courier.getPassword());
        ValidatableResponse response = courierApi.loginCourier(newCourier);
        String courierId = response.extract().jsonPath().getString("id");
        response = courierApi.deleteCourier(courierId);
        Assertions.assertEquals(200,response.extract().statusCode());
    }
}
