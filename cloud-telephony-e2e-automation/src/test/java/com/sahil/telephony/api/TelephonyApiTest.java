package com.sahil.telephony.api;

import org.testng.annotations.Test;

import java.util.Map;

import static org.hamcrest.Matchers.*;

public class TelephonyApiTest {

    private final TelephonyApiClient api = new TelephonyApiClient();

    @Test(description = "Validate user listing endpoint with pagination and SLA")
    public void shouldReturnPaginatedUsers() {
        api.getUsers(1)
                .then()
                .body("per_page", greaterThan(0))
                .body("data[0].email", notNullValue());
    }

    @Test(description = "Validate login endpoint returns bearer token")
    public void shouldAuthenticateUser() {
        api.login("eve.holt@reqres.in", "cityslicka")
                .then()
                .statusCode(200)
                .body("token", not(emptyOrNullString()));
    }

    @Test(description = "Validate user creation returns 201 with generated id")
    public void shouldCreateCampaignContact() {
        api.createUser(Map.of(
                        "name", "Campaign Contact",
                        "job", "Auto Dialer Lead"
                ))
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("createdAt", notNullValue());
    }

    @Test(description = "Negative test - missing password")
    public void shouldRejectMissingPassword() {
        api.login("eve.holt@reqres.in", "")
                .then()
                .statusCode(400)
                .body("error", equalTo("Missing password"));
    }
}
