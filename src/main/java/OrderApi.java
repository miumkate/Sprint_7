import io.qameta.allure.Step;
import io.restassured.response.ValidatableResponse;

public class OrderApi extends HttpClient {

    private static final String PATH_ORDERS = "/api/v1/orders";
    private static final String PATH_ORDERS_TRACK = "/api/v1/orders/track?t=";


    @Step ("Получение списка заказов")
    public ValidatableResponse getOrders(){
        return  doGetRequest(PATH_ORDERS);
    }

    @Step ("Создание нового заказа")
    public ValidatableResponse createOrder(ModelOrder order){
        return doPostRequest(PATH_ORDERS,order);
    }

    @Step ("Получение заказа по трек-номеру")
    public ValidatableResponse getOrderByTrack(int trackNumber){
        return  doGetRequest(PATH_ORDERS_TRACK+trackNumber);
    }
}
