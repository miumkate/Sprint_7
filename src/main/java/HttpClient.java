import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.filter.log.ErrorLoggingFilter;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.response.ValidatableResponse;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import java.util.Map;
import static io.restassured.RestAssured.given;

public abstract class HttpClient {

    private static final String BASE_URL = "https://qa-scooter.praktikum-services.ru";

    protected static RequestSpecification baseRequestSpecification(){
        return new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .addHeader("Content-Type","application/json")
                .addFilter(new ErrorLoggingFilter())
                .addFilter(new AllureRestAssured())
                .build();
    }

    protected static ResponseSpecification baseResponseSpecification(){
        return new ResponseSpecBuilder()
                .build();
    }

    protected ValidatableResponse doGetRequest(String path){
        return given()
                .spec(baseRequestSpecification())
                .get(path)
                .then()
                .spec(baseResponseSpecification());
    }

    protected ValidatableResponse doPostRequest(String path, Object body){
        return given()
                .spec(baseRequestSpecification())
                .body(body)
                .post(path)
                .then()
                .spec(baseResponseSpecification());
    }

    protected ValidatableResponse doPostRequest(String path, Object body, Map<String,String> params){
        return given()
                .spec(baseRequestSpecification())
                .body(body)
                .params(params)
                .post(path)
                .then()
                .spec(baseResponseSpecification());
    }
}


