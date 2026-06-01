package order;

import courier.BaseTest;
import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.notNullValue;

public class GetOrdersListTest extends BaseTest {

    OrderSteps orderSteps = new OrderSteps();

    @Test
    @DisplayName("Возвращается список заказов")
    @Description("В теле ответа есть orders")
    void getOrdersListTest() {

        orderSteps.getOrdersList()
                .then()
                .statusCode(200)
                .body("orders", notNullValue());
    }
}