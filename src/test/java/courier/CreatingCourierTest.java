package courier;

import groovyjarjarpicocli.CommandLine;
import io.qameta.allure.Param;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledIfSystemProperties;
import io.qameta.allure.Description; // импорт Description
import io.qameta.allure.Step; // импорт Step
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.equalTo;

public class CreatingCourierTest extends BaseTest{

    @Test
    @DisplayName("Курьера можно создать")
    @Description("Запрос возвращает код 201 и текст \"true\"")
    public void canCreateCourierTest(){
        Courier courier = new Courier(
                "login_" + System.currentTimeMillis(),
                "password",
                "Courier"
        );

        courierSteps.createCourier(courier)
                .then()
                .statusCode(201)
                .body("ok", equalTo(true));

        courierId = courierSteps.idCourier(courier);
    }

    @Test
    @DisplayName("Нельзя создать двух одинаковых курьеров")
    @Description("Запрос возвращает код 409 и текст \"Этот логин уже используется\"")
    public  void cannotСreateTwoIdenticalCouriersTest(){
        Courier courier = new Courier(
                "duplicate_" + System.currentTimeMillis(),
                "password",
                "Courier"
        );
        courierSteps.createCourier(courier)
                .then()
                .statusCode(201);
        courierId = courierSteps.idCourier(courier);
        courierSteps.createCourier(courier)
                .then()
                .statusCode(409)
                .body("message", containsString("Этот логин уже используется"));
    }

    @ParameterizedTest
    @CsvSource({
            ",Password",
            "Login,",
            ","
    })
    @DisplayName("Нельзя создать курьера с незаполненными полями")
    @Description("Если одного из полей нет, запрос возвращает ошибку 400 и текст \"Недостаточно данных для создания учетной записи\" ")
    public void  cannotСreateСourierWithEmptyFields(String login, String password){
        Courier courier = new Courier(login, password, "Courier");

        courierSteps.createCourier(courier)
                .then()
                .statusCode(400)
                .body("message", equalTo("Недостаточно данных для создания учетной записи"));
    }


}
