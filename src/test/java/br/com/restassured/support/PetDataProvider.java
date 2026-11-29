package br.com.restassured.support;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.empty;
import static org.hamcrest.Matchers.not;

public class PetDataProvider {

    public static long findPetIdByStatus(String status) {
        return
            given()
                .queryParam("status", status)
            .when()
                .get("/pet/findByStatus")
            .then()
                .statusCode(SC_OK)
                .body("$", not(empty()))
                .extract()
                    .jsonPath()
                        .getLong("[0].id");
    }
}