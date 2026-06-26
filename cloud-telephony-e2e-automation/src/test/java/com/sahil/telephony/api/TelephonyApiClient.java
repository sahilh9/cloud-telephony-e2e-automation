package com.sahil.telephony.api;

import com.sahil.telephony.utils.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class TelephonyApiClient {

    static {
        RestAssured.baseURI = ConfigReader.get("base.api.url");
    }

    public Response login(String email, String password) {
        return given()
                .contentType(ContentType.JSON)
                .body(Map.of("email", email, "password", password))
                .when()
                .post("/login")
                .then()
                .extract()
                .response();
    }

    public Response getUsers(int page) {
        return given()
                .queryParam("page", page)
                .when()
                .get("/users")
                .then()
                .statusCode(200)
                .body("page", equalTo(page))
                .body("data", not(empty()))
                .time(lessThan(Long.parseLong(ConfigReader.get("api.timeout.ms"))))
                .extract()
                .response();
    }

    public Response createUser(Map<String, Object> payload) {
        return given()
                .contentType(ContentType.JSON)
                .body(payload)
                .when()
                .post("/users")
                .then()
                .extract()
                .response();
    }
}
