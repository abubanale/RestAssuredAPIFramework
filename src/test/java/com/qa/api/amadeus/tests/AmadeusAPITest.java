package com.qa.api.amadeus.tests;

import com.qa.api.base.BaseTest;
import com.qa.api.manager.ConfigManager;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeMethod;

public class AmadeusAPITest extends BaseTest {

    private String accessToken;

    @BeforeMethod
    public void getOauth2Token() {

        Response response = restClient.post(BASE_URL_OAUTH2_AMADEUS, AMADEUS_OAUTH2_TOKEN_ENDPOINT, ConfigManager.get("client_id"), ConfigManager.get("granttype"), ConfigManager.get("client_secret"), ContentType.URLENC);

        accessToken = response.jsonPath().getString("access_token");
        System.out.println("Access token is  : " + accessToken);
    }

}
