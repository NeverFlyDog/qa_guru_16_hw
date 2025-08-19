package ru.example.tests;

import org.junit.jupiter.api.BeforeAll;

import static io.restassured.RestAssured.*;
import static ru.example.specs.RequestSpec.defaultRequestSpec;

public class BaseTest {
    @BeforeAll
    public static void setUp() {
        baseURI = "https://reqres.in";
        basePath = "/api";

        requestSpecification = given().spec(defaultRequestSpec);
    }
}
