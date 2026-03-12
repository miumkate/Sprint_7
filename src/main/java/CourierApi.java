import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;
import static io.restassured.RestAssured.given;

public class CourierApi extends HttpClient{

    private static final String BASE_PATH_COURIER = "/api/v1/courier/";
    private static final String PATH_LOGIN_COURIER = BASE_PATH_COURIER+"login";

    @Step("Создание курьера")
    public ValidatableResponse createCourier(ModelCourier courier){
        return doPostRequest(BASE_PATH_COURIER,courier);
    }

    @Step("Удаление курьера")
    public ValidatableResponse deleteCourier(String id){
        return given()
                .spec(baseRequestSpecification())
                .when()
                .delete(BASE_PATH_COURIER+id)
                .then()
                .spec(baseResponseSpecification());
    }

    @Step("Логин курьера")
    public ValidatableResponse loginCourier(ModelCourier courier){
        return doPostRequest(PATH_LOGIN_COURIER, courier);
    }
}


