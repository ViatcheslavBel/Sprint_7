package courier;

import io.restassured.RestAssured;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

public class BaseTest {
    protected CourierSteps courierSteps;
    protected int courierId;

    @BeforeEach
    public void setUp() {

        RestAssured.baseURI = "https://qa-scooter.education-services.ru/";
         courierSteps = new CourierSteps();
    }

    @AfterEach
    public void tearDown() {
        if(courierId != 0){
            courierSteps.deleteCourier(courierId);
        }
    }
}
