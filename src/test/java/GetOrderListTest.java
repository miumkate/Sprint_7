import io.qameta.allure.Description;
import io.restassured.response.ValidatableResponse;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class GetOrderListTest {
    @Test
    @DisplayName("Успешное получение списка заказов")
    @Description("Список заказов")
    public void getOrdersList(){

        OrderApi orderApi = new OrderApi();
        ValidatableResponse response = orderApi.getOrders();

        assertEquals(200,response.extract().statusCode());
        assertNotNull(response.body("orders", Matchers.notNullValue()));
    }

    @Test
    @DisplayName("Успешное получение заказа по трек-номеру")
    @Description("Заказ по трек-номеру")
    public void getOrderByTrack(){
        int trackNumber = 864268;
        OrderApi orderApi = new OrderApi();
        ValidatableResponse response = orderApi.getOrderByTrack(trackNumber);

        assertEquals(200,response.extract().statusCode());
        response.body("order", Matchers.notNullValue());
    }
}