package com.qa.api.gorest.tests;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;

public class GetUserTest extends BaseTest {

    @Test
    public void getAllUsersTest() {
        ChainTestListener.log("get all users api test");
        Response response = restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.statusCode(), 200);
        Assert.assertTrue(response.statusLine().contains("OK"));
    }

    @Test
    public void getAllUsersWithQueryParamTest() {
        HashMap<String, Object> map = new HashMap<String, Object>();
        map.put("name", "Tara Shah");
        map.put("status", "inactive");
        Response response = restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, map, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertTrue(response.statusLine().contains("OK"));
    }

    @Test
    public void getSingleUserTest() {
        String userId = "8088977";
        Response response = restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT + "/" + userId, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertTrue(response.statusLine().contains("OK"));
        Assert.assertEquals(response.jsonPath().getString("id"), userId);
    }
}
