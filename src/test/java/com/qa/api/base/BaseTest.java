package com.qa.api.base;

import com.aventstack.chaintest.plugins.ChainTestListener;
import com.qa.api.client.RestClient;
import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Listeners;

//@Listeners(ChainTestListener.class)
public class BaseTest {

    protected RestClient restClient;

    //************** API Base URLs *************//
    protected final static String BASE_URL_GOREST = "https://gorest.co.in";
    protected final static String BASE_URL_CONTACTS = "https://thinking-tester-contact-list.herokuapp.com";
    protected final static String BASE_URL_REQRES = "https://reqres.in";
    protected final static String BASE_URL_PRODUCTS = "https://fakestoreapi.com/products";
    protected final static String BASE_URL_OAUTH2_AMADEUS = "https://test.api.amadeus.com";


    //************** API End Points *************//
    protected final static String GOREST_USERS_ENDPOINT = "/public/v2/users";
    protected final static String CONTACTS_LOGIN_ENDPOINT = "/users/login";
    protected final static String CONTACTS_ENDPOINT = "/contacts";
    protected final static String REQRES_ENDPOINT = "/api/users";
    protected final static String PRODUCTS_ENDPOINT = "/api/products";
    protected final static String AMADEUS_OAUTH2_TOKEN_ENDPOINT = "/v1/security/oauth2/token";

    @BeforeSuite
    public void setupAllureReport() {
        RestAssured.filters(new AllureRestAssured());
    }

    @BeforeTest
    public void setup() {
        restClient = new RestClient();
    }

}
