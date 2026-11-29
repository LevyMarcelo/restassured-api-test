package br.com.restassured.base;

import br.com.restassured.config.Configuration;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.basePath;
import static io.restassured.RestAssured.baseURI;

public abstract class BaseTest {

    @BeforeClass(alwaysRun = true)
    public void beforeClass() {
        Configuration configuration = new Configuration();

        baseURI = configuration.getBaseUrl();
        basePath = configuration.getBasePath();
    }
}
