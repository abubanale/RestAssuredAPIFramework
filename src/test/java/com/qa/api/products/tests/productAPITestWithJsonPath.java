package com.qa.api.products.tests;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class productAPITestWithJsonPath extends BaseTest {

    @Test
    public void getProductTest() {

        Response response=restClient.get(BASE_URL_GOREST,PRODUCTS_ENDPOINT,null,null, AuthType.NO_AUTH, ContentType.JSON);

    }
}
