package com.qa.api.contacts.tests;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import com.qa.api.pojo.ContractsCredentials;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ContactsAPITest extends BaseTest {
    private String tokenId;

    @BeforeMethod
    public void getToken() {
        ContractsCredentials creds = ContractsCredentials.builder().
                email("akinchan.bubanale@gmail.com").
                password("Password@1").
                build();

        Response response = restClient.post(BASE_URL_CONTACTS, CONTACTS_LOGIN_ENDPOINT, creds, null, null, AuthType.NO_AUTH, ContentType.JSON);

        tokenId = response.jsonPath().getString("token");
        System.out.println("generated token is : " + tokenId);
        ConfigManager.set("bearer_token",tokenId);
    }

    @Test
    public void getAllContactsTest() {
        Response response = restClient.get(BASE_URL_CONTACTS, CONTACTS_ENDPOINT, null, null, AuthType.BEARER_TOKEN, ContentType.JSON);
        Assert.assertEquals(response.statusCode(),200);

    }


}
