package com.qa.api.gorest.tests;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AppConstants;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.NewUser;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import qcom.qa.api.utils.ExcelUtil;
import qcom.qa.api.utils.StringUtils;

import java.io.File;

public class CreateUserTest extends BaseTest {

    private String tokenId;


    @BeforeClass
    public void setupToken() {
        tokenId = "";
        ConfigManager.set("bearer_token", tokenId);
    }

    //data provider is always two-dimensional object array
    @DataProvider
    public Object[][] getUserData() {
        return new Object[][]{
                {"priyanka", "female", "active"},
                {"ranjith", "male", "inactive"},
                {"elmar", "male", "active"}

        };
    }

    public Object[][] getUserExcelData() {
        return ExcelUtil.readData(AppConstants.CREATE_USER_SHEET_NAME);
    }

    //this test will be running three times
    @Test(dataProvider = "getUserExcelData")
    public void createAUserTest(String name, String gender, String status) {
        NewUser user = new NewUser(null, name, StringUtils.getRandomEmailId(), gender, status);
        Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, user, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.jsonPath().getString("name"), name);
        Assert.assertNotNull(response.jsonPath().getString("id"));
    }

    @Test
    public void createAUserWithJsonString() {

        String userJson = "{\n" +
                "    \"id\": 808111,\n" +
                "    \"name\": \"ranger1\",\n" +
                "    \"email\": \"ranger1@nal.com\",\n" +
                "    \"gender\": \"male\",\n" +
                "    \"status\": \"active\"\n" +
                "}";
        Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, userJson, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.jsonPath().getString("name"), "ranger1");
        Assert.assertNotNull(response.jsonPath().getString("id"));
    }

    @Test
    public void createAUserWithJsonFile() {

        File userFile = new File("./src/test/resources/Jsons/user.json");

        String json = userFile.toString();
        Response response = restClient.post(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, userFile, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.jsonPath().getString("name"), "dummyUser1");
        Assert.assertNotNull(response.jsonPath().getString("id"));
    }
}
