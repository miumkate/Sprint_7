import io.qameta.allure.Description;
import io.restassured.response.ValidatableResponse;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

public class CreateOrderTest {

    @ParameterizedTest
    @MethodSource("newOrders")
    @DisplayName("Успешное создание заказа")
    @Description("Заказ создан")
    public void createOrder(ModelOrder newOrder){
        OrderApi orderApi = new OrderApi();
        ValidatableResponse response = orderApi.createOrder(newOrder);

        Assertions.assertEquals(201,response.extract().statusCode());
        String track = response.extract().jsonPath().getString("track");
        System.out.println(track);
        Assertions.assertNotNull(track);
    }

    static Stream<ModelOrder> newOrders() {
        GenerateData generateData = new GenerateData();
        String[] colors = generateData.getColors();
        String[] color = {generateData.getColor()};
        String salt = generateData.getRandomDataSalt();

        return Stream.of(
                new ModelOrder("Никита"+salt,"Васильев"+salt,
                        "443406, г. Самара, ул. Заречная, 46, оф. 95 "+salt, "Орехово",
                        "+7 (970) 316-37-29",
                        generateData.getRandomRentTime(),
                        "2026-03-15",
                        "Пользовательский опыт - один из важнейших критериев."+salt, colors),
                new ModelOrder("Тамара"+salt,"Лаишевская"+salt,
                        "603202, г. Нижний Новгород, ул. Полевая, 23, оф. 97 "+salt, "Бульвар Адмирала Ушакова",
                        "+7 (970) 316-37-29",
                        generateData.getRandomRentTime(),
                        "2026-04-26",
                        salt, color),
                new ModelOrder("Вас"+salt,"Клайв"+salt,
                        "445567, г. Тольятти, ул. Рабочая, 39, оф. 37 "+salt, "Воробьёвы горы",
                        "8-924-529-07-62",
                        generateData.getRandomRentTime(),
                        "2026-03-30",
                        "Прочие виды страхования, не включенные в другие группировки."+salt)
        );
    }
}
