package ru.example.specs;

import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.with;
import static io.restassured.http.ContentType.JSON;
import static ru.example.utils.CustomAllureListener.withCustomTemplates;

public class RequestSpec {
    public static final RequestSpecification defaultRequestSpec = baseSpec("reqres-free-v1");
    public static final RequestSpecification requestSpecWithBadKey = baseSpec("wrong-key");

    private static RequestSpecification baseSpec(String apiKey) {
        return with()
                .header("x-api-key", apiKey)
                .filter(withCustomTemplates())
                .log().all()
                .contentType(JSON);
    }
}
