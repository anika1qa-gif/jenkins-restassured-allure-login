package com.learning.login;

import io.qameta.allure.*;
import io.restassured.RestAssured;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Epic("Login API")
@Feature("Authentication")
class LoginApiTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void configureRestAssured() {
        RestAssured.baseURI = "http://localhost";
        RestAssured.port = port;
    }

    @Test
    @Story("Successful login")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Verify that valid demo credentials return HTTP 200 and a success response.")
    void shouldLoginWithValidCredentials() {
        given()
            .contentType("application/json")
            .body("""
                {"username":"student","password":"Password123"}
                """)
        .when()
            .post("/api/login")
        .then()
            .statusCode(200)
            .body("success", equalTo(true))
            .body("message", equalTo("Login successful"))
            .body("username", equalTo("student"))
            .body("token", not(emptyOrNullString()));
    }

    @Test
    @Story("Unsuccessful login")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that an incorrect password is rejected.")
    void shouldRejectInvalidPassword() {
        given()
            .contentType("application/json")
            .body("""
                {"username":"student","password":"wrong-password"}
                """)
        .when()
            .post("/api/login")
        .then()
            .statusCode(401)
            .body("success", equalTo(false))
            .body("message", equalTo("Invalid username or password"));
    }

    @Test
    @Story("Required fields")
    @Severity(SeverityLevel.NORMAL)
    @Description("Verify that an empty username and password are rejected.")
    void shouldRejectEmptyCredentials() {
        given()
            .contentType("application/json")
            .body("""
                {"username":"","password":""}
                """)
        .when()
            .post("/api/login")
        .then()
            .statusCode(400)
            .body("success", equalTo(false))
            .body("message", equalTo("Username and password are required"));
    }

    @Test
    @Story("Login page availability")
    @Severity(SeverityLevel.MINOR)
    void shouldDisplayLoginPage() {
        given()
        .when()
            .get("/")
        .then()
            .statusCode(200)
            .contentType(containsString("text/html"))
            .body(containsString("Welcome back"));
    }
}
