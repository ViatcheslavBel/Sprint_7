package courier;

import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.hamcrest.Matchers.equalTo;

public class LoginCourierTest extends BaseTest {
    @Test
    @DisplayName("Курьер может авторизоваться")
    @Description("Успешный запрос возвращает id")
    public void CourierCanLoginTest() {
        Courier courier = new Courier(
                "login_" + System.currentTimeMillis(),
                "password",
                "Courier"
        );
        courierSteps.createCourier(courier);
        courierId = courierSteps.idCourier(courier);

        courierSteps.loginCourier(courier)
                .then().statusCode(200)
                .and().body("id", equalTo(courierSteps.idCourier(courier)));
    }
    @ParameterizedTest
    @CsvSource(value = {
            "login, ''",
            "'', password",
            "'', ''"
    })
    @DisplayName("Если какого-то поля нет, запрос возвращает ошибку")
    @Description("Запрос возвращает ошибку 400 и текст \"Недостаточно данных для входа\"")
    void cannotLoginWithoutRequiredFieldsTest(String login, String password) {

        Courier courier = new Courier(login, password, null);

        courierSteps.loginCourier(courier)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для входа"));
    }
    @Test
    @DisplayName("Ошибка при неправильном логине")
    @Description("Система возвращает 404")
    void cannotLoginWithWrongLoginTest() {

        Courier courier = new Courier(
                "login_" + System.currentTimeMillis(),
                "password",
                null
        );
        courierSteps.createCourier(courier);

        Courier wrongLoginCourier = new Courier(
                "wrongLogin",
                "password",
                null
        );

        courierId = courierSteps.idCourier(courier);


        courierSteps.loginCourier(wrongLoginCourier)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Ошибка при неправильном пароле")
    @Description("Система возвращает 404")
    void cannotLoginWithWrongPasswordTest() {

        Courier courier = new Courier(
                "login_" + System.currentTimeMillis(),
                "password",
                null
        );

        courierSteps.createCourier(courier);

        courierId = courierSteps.idCourier(courier);

        Courier wrongPasswordCourier = new Courier(
                courier.getLogin(),
                "password222",
                null
        );

        courierSteps.loginCourier(wrongPasswordCourier)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }

    @Test
    @DisplayName("Нельзя авторизоваться под несуществующим пользователем")
    @Description("Система возвращает 404")
    void cannotLoginNonExistentCourierTest() {

        Courier courier = new Courier(
                "not_existing_" + System.currentTimeMillis(),
                "password",
                null
        );

        courierSteps.loginCourier(courier)
                .then()
                .statusCode(404)
                .body("message", equalTo("Учетная запись не найдена"));
    }
}
