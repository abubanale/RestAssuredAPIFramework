package com.qa.api.gorest.tests;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateUserTest extends BaseTest {


    @Test
    public void updateUserTest() {

        //1, create a user -POST
        String userJson = "{\n" +
                "    \"id\": 808111,\n" +
                "    \"name\": \"ranger10\",\n" +
                "    \"email\": \"ranger10@nal.com\",\n" +
                "    \"gender\": \"male\",\n" +
                "    \"status\": \"active\"\n" +
                "}";
        Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, userJson, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.jsonPath().getString("name"), "ranger10");
        Assert.assertNotNull(response.jsonPath().getString("id"));

        // Fetch the userId
        String userId = response.jsonPath().getString("id");
        System.out.println("userId is :" + userId);

        //GET call and assertions
        Response responseGET = restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT + "/" + userId, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.jsonPath().getString("name"), "ranger10");
        Assert.assertEquals(response.jsonPath().getString("email"), "ranger10@nal.com");

        //PUT call -Update.
        String updatedUserJson = "{\n" +
                "    \"id\": 808111,\n" +
                "    \"name\": \"ranger10\",\n" +
                "    \"email\": \"ranger10@nal.com\",\n" +
                "    \"gender\": \"male\",\n" +
                "    \"status\": \"inactive\"\n" +
                "}";

        Response responsePUT = restClient.put(BASE_URL_GOREST, GOREST_USERS_ENDPOINT + "/" + userId, updatedUserJson, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.jsonPath().getString("name"), "ranger10");
        Assert.assertEquals(responsePUT.jsonPath().getString("status"), "inactive");
    }

}
