
package br.com.restassured.tests.healthcheck;

import br.com.restassured.base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.when;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.notNullValue;

public class ApiAvailabilityTest extends BaseTest {

    @Test(groups = {"health_check"}, description = "CT-001: Verificação de disponibilidade da API")
    public void apiAvailabilityCheck() {
        when().
            get("/swagger.json").
        then().
            statusCode(SC_OK).
            body("swagger", notNullValue());
    }
}
