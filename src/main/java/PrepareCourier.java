import io.restassured.response.ValidatableResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PrepareCourier {

    public String getCourierId(){
        GenerateData generateData = new GenerateData();
        CourierApi courierApi = new CourierApi();

        String salt = generateData.getRandomDataSalt();
        String login = "kate_po_" + salt;
        String password = "katepo" + salt;

        ModelCourier newCourier = new ModelCourier(login,password,"Katerine");
        ValidatableResponse response = courierApi.createCourier(newCourier);
        assertEquals(201,response.extract().statusCode());

        newCourier = new ModelCourier(login,password);
        response = courierApi.loginCourier(newCourier);
        assertEquals(200,response.extract().statusCode());

        return response.extract().jsonPath().getString("id");
    }



}
