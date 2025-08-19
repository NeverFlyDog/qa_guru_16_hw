package ru.example.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import ru.example.models.*;

import static io.qameta.allure.Allure.step;
import static io.restassured.RestAssured.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static ru.example.specs.RequestSpec.requestSpecWithBadKey;
import static ru.example.specs.ResponseSpec.responseSpec;

public class UsersTests extends BaseTest {

    @DisplayName("Получение списка пользователей на второй странице")
    @Test
    void getUsersListTest() {
        UsersListResponse response = step("Запрашиваем список пользователей со второй страницы", () ->
                given()
                        .queryParam("page", 2)
                    .when()
                        .get("/users")
                    .then()
                        .spec(responseSpec(200))
                        .extract().as(UsersListResponse.class)
        );

        step("Проверяем номер страницы", () ->
                assertEquals(2, response.getPage())
        );
        step("Проверяем количество элементов на странице", () ->
                assertEquals(6, response.getPerPage())
        );
        step("Проверяем общее количество пользователей", () ->
                assertEquals(12, response.getTotal())
        );
        step("Проверяем общее количество страниц", () ->
                assertEquals(2, response.getTotalPages())
        );
        step("Проверяем размер списка пользователей", () ->
                assertEquals(6, response.getUsers().size())
        );
    }

    @DisplayName("Получение пользователя по id")
    @Test
    void getUserByIdTest() {
        SingleUserResponse response = step("Отправляем запрос на получение пользователя", () ->
                get("/users/6")
                    .then()
                        .spec(responseSpec(200))
                        .extract().as(SingleUserResponse.class)
        );

        step("Проверяем id пользователя", () ->
                assertEquals(6, response.getUser().getId())
        );
        step("Проверяем email пользователя", () ->
                assertEquals("tracey.ramos@reqres.in", response.getUser().getEmail())
        );
        step("Проверяем имя пользователя", () ->
                assertEquals("Tracey", response.getUser().getFirstName())
        );
        step("Проверяем фамилию пользователя", () ->
                assertEquals("Ramos", response.getUser().getLastName())
        );
    }

    @DisplayName("Получение несуществующего пользователя")
    @Test
    void getUserByIdNotFoundTest() {
        get("/users/99")
            .then()
                .spec(responseSpec(404));

        step("Отправляем запрос на получение пользователя с несуществующим id", () ->
                get("/users/99")
                    .then()
                        .spec(responseSpec(404))
        );
    }

    @DisplayName("Создание нового пользователя")
    @Test
    void registerUserTest() {
        UserCreateRequest request = new UserCreateRequest("John Doe", "Agent");

        UserCreateResponse response = step("Отправляем запрос на создание пользователя", () ->
                given()
                        .body(request)
                    .when()
                        .post("/users")
                    .then()
                        .spec(responseSpec(201))
                        .extract().as(UserCreateResponse.class)
        );

        step("Проверяем имя пользователя", () ->
                assertEquals("John Doe", response.getName())
        );
        step("Проверяем должность пользователя", () ->
                assertEquals("Agent", response.getJob())
        );
        step("Проверяем, что id не пустое", () ->
                assertNotNull(response.getId())
        );
        step("Проверяем, что createdAt заполнено", () ->
                assertNotNull(response.getCreatedAt())
        );
    }

    @DisplayName("Обновление пользователя методом PATCH")
    @Test
    void patchUpdateUserTest() {
        UserUpdateRequest request = new UserUpdateRequest("Jane Doe", "Manager");

        UserUpdateResponse response = step("Отправляем PATCH-запрос на обновление пользователя", () ->
                given()
                        .body(request)
                    .when()
                        .patch("/users/11")
                    .then()
                        .spec(responseSpec(200))
                        .extract().as(UserUpdateResponse.class)
        );

        step("Проверяем имя пользователя", () ->
                assertEquals("Jane Doe", response.getName())
        );
        step("Проверяем должность пользователя", () ->
                assertEquals("Manager", response.getJob())
        );
        step("Проверяем, что updatedAt заполнено", () ->
                assertNotNull(response.getUpdatedAt())
        );
    }

    @DisplayName("Обновление пользователя методом PATCH с неправильным API ключом")
    @Test
    void patchUpdateUserWithWrongApiKeyTest() {
        UserUpdateRequest request = new UserUpdateRequest("Jane Doe", "Manager");

        step("Отправляем PATCH-запрос с некорректным API ключом", () ->
                given()
                        .spec(requestSpecWithBadKey)
                        .body(request)
                    .when()
                        .patch("/users/11")
                    .then()
                        .spec(responseSpec(403))
        );
    }

    @DisplayName("Обновление пользователя методом PUT")
    @Test
    void putUpdateUserTest() {
        UserUpdateRequest request = new UserUpdateRequest("Michael Brown", "Director");

        UserUpdateResponse response = step("Отправляем PUT-запрос на обновление пользователя", () ->
                given()
                        .body(request)
                    .when()
                        .patch("/users/12")
                    .then()
                        .spec(responseSpec(200))
                        .extract().as(UserUpdateResponse.class)
        );

        step("Проверяем имя пользователя", () ->
                assertEquals("Michael Brown", response.getName())
        );
        step("Проверяем должность пользователя", () ->
                assertEquals("Director", response.getJob())
        );
        step("Проверяем, что updatedAt заполнено", () ->
                assertNotNull(response.getUpdatedAt())
        );
    }


    @DisplayName("Обновление пользователя методом PATCH с неправильным API ключом")
    @Test
    void putUpdateUserWithWrongApiKeyTest() {
        UserUpdateRequest request = new UserUpdateRequest("Michael Brown", "Director");

        step("Отправляем PATCH-запрос с некорректным API ключом", () ->
                given()
                        .spec(requestSpecWithBadKey)
                        .body(request)
                    .when()
                        .patch("/users/12")
                    .then()
                        .spec(responseSpec(403))
        );
    }

    @DisplayName("Удаление пользователя по ID")
    @Test
    void deleteUserTest() {
        step("Отправляем запрос на удаление пользователя", () ->
                delete("/users/6")
                    .then()
                        .spec(responseSpec(204))
        );
    }
}
