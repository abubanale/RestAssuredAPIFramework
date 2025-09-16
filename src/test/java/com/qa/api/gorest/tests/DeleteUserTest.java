package com.qa.api.gorest.tests;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import qcom.qa.api.utils.StringUtils;

import java.io.File;

public class DeleteUserTest extends BaseTest {

    @Test
    public void deleteUsertest() {

        StringUtils utils = new StringUtils();
        utils.getRandomEmailId();

        File file = new File("./src/test/resources/Jsons/user.json");

        //Create user - POST
        Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, file, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.jsonPath().getString("name"), "dummyUser6");

        //Fetch user
        String userId = response.jsonPath().getString("id");
        System.out.println("userId is : " + userId);

        //GET call and assertions
        Response responseGET = restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT + "/" + userId, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(responseGET.jsonPath().getString("name"), "dummyUser6");
        Assert.assertEquals(responseGET.jsonPath().getString("id"), userId);

        //Delete call - DELETE
        Response responseDELETE = restClient.delete(BASE_URL_GOREST, GOREST_USERS_ENDPOINT + "/" + userId, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertTrue(responseDELETE.statusLine().contains("No Content"));

    }
}
