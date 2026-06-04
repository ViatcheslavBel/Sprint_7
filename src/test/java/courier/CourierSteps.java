package courier;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class CourierSteps {
    @Step("Создание курьера")
    public Response createCourier(Courier courier){
        return given()
                .header("Content-type", "application/json")
                .body(courier)
                .post("/api/v1/courier");
    }
    @Step("Логин курьера")
    public Response loginCourier(Courier courier){
        return given()
                .header("Content-Type", "application/json")
                .body(courier)
                .post("/api/v1/courier/login");
    }
    @Step("Получение Id курьера")
    public int idCourier(Courier courier){
        return loginCourier(courier)
                .then()
                .extract()
                .path("id");
    }


    @Step("Удаление курьера")
    public Response deleteCourier(int courierId){
        return given()
                .delete("/api/v1/courier/" + courierId);
    }


}
