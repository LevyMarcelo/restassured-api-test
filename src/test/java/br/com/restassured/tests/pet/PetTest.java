
package br.com.restassured.tests.pet;

import br.com.restassured.base.BaseTest;
import org.testng.annotations.Test;

import static br.com.restassured.support.PetDataProvider.findPetIdByStatus;
import static io.restassured.RestAssured.when;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.apache.http.HttpStatus.SC_NOT_FOUND;
import static org.apache.http.HttpStatus.SC_OK;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.collection.IsEmptyCollection.empty;
import static org.hamcrest.core.IsNot.not;
import static org.hamcrest.text.IsEmptyString.emptyOrNullString;

public class PetTest extends BaseTest {

    @Test(groups = {"contract"}, description = "CT-002: Validação do contrato de resposta ao consultar pet pelo ID")
    public void getPetByIdShouldMatchSchema() {
        when().
            get("/pet/" + findPetIdByStatus("available")).
        then().
            statusCode(SC_OK).
            body(matchesJsonSchemaInClasspath("schemas/pet.json"));
    }

    @Test(groups = {"positive"}, description = "CT-003: Consultar pet pelo ID com sucesso")
    public void getPetByIdShouldReturnSuccess() {
        long petId = findPetIdByStatus("available");

        when().
            get("/pet/" + petId).
        then().
            statusCode(SC_OK).
            body("id", is(petId)).
            body("name", not(emptyOrNullString())).
            body("photoUrls", not(empty())).
            body("status", is("available"));

    }

    @Test(groups = {"negative"}, description = "CT-004: Falha ao consultar pet pelo ID")
    public void getPetByIdShouldReturnNotFound() {
        when().
            get("/pet/" + "999999999999").
        then().
            statusCode(SC_NOT_FOUND).
            body("message", is("Pet not found"));
    }
}
