package com.qa.api.gorest.tests;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.NewUser;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import qcom.qa.api.utils.JsonUtils;

public class GetAUserWithDeserializationnTest extends BaseTest {

    private String tokenId;

    @BeforeClass
    public void setupToken() {
        tokenId = "b73d32190ae92160ea27d720c76dde984a9e17f5946ecd4f8286617d7624f25b";
        ConfigManager.set("bearer_token", tokenId);

    }

    @Test
    public void createAUserTest() {
        NewUser user = new NewUser(null, "ranger13", "ranger13@nal.com", "male", "active");
        Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.jsonPath().getString("name"), "ranger13");
        Assert.assertNotNull(response.jsonPath().getString("id"));

        String userId = response.jsonPath().getString("id");
        System.out.println("userId is : " + userId);

        //GET call and assertions
        Response responseGET = restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT + "/" + userId, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.statusCode(), 201);

        NewUser newUserResponse = JsonUtils.deserialize(responseGET, NewUser.class);

        Assert.assertEquals(newUserResponse.getName(), user.getName());
        Assert.assertEquals(newUserResponse.getEmail(), user.getEmail());
        Assert.assertEquals(newUserResponse.getStatus(), user.getStatus());
        Assert.assertEquals(newUserResponse.getGender(), user.getGender());


    }
}
