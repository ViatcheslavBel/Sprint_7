package order;

import courier.BaseTest;
import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.notNullValue;

public class CreatingOrderTest extends BaseTest {

    OrderSteps orderSteps = new OrderSteps();

    static Stream<List<String>> colorsData() {
        return Stream.of(
                List.of("BLACK"),
                List.of("GREY"),
                List.of("BLACK", "GREY"),
                List.of()
        );
    }

    @ParameterizedTest
    @MethodSource("colorsData")
    @DisplayName("Можно создать заказ с разными цветами")
    @Description("Тело ответа содержит track")
    void canCreateOrderWithDifferentColorsTest(List<String> colors) {

        Order order = new Order(
                "Иван",
                "Иванов",
                "Москва",
                "ВДНХ",
                "+78005553535",
                5,
                "2026-06-10",
                "Комментарий",
                colors
        );

        orderSteps.createOrder(order)
                .then()
                .statusCode(201)
                .body("track", notNullValue());
    }
}