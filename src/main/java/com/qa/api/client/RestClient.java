package com.qa.api.client;

import com.qa.api.constants.AuthType;
import com.qa.api.exception.APIException;
import com.qa.api.manager.ConfigManager;
import io.restassured.RestAssured;

import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.equalTo;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.io.File;
import java.util.Map;

public class RestClient {

    //we are going to write various methods here

    //define the response specs:

    private ResponseSpecification responseSpec200 = RestAssured.expect().statusCode(200);
    private ResponseSpecification responseSpec201 = RestAssured.expect().statusCode(201);
    private ResponseSpecification responseSpec204 = RestAssured.expect().statusCode(204);
    private ResponseSpecification responseSpec400 = RestAssured.expect().statusCode(400);
    private ResponseSpecification responseSpec200or201 = RestAssured.expect().statusCode(anyOf(equalTo(200), equalTo(201)));
    private ResponseSpecification responseSpec200or404 = RestAssured.expect().statusCode(anyOf(equalTo(200), equalTo(404)));


    private RequestSpecification setupRequest(String baseURL, ContentType contentType, AuthType authType) {

        RequestSpecification request = RestAssured.given().log().all()
                .baseUri(baseURL)
                .contentType(contentType)
                .accept(contentType);

        switch (authType) {
            case BEARER_TOKEN:
                request.header("Authorization", "Bearer " + ConfigManager.get("bearer_token"));
                break;

            case OAUTH2:
                request.header("Authorization", "Bearer " + "Oauth2 token need to generate");
                break;

            case BASIC_AUTH:
                request.header("Authorization", "Basic " + "==basicAuth token==");
                break;

            case NO_AUTH:
                System.out.println("Auth is not required..");
                break;

            default:
                System.out.println("this auth is not supported....Please pass the right AuthType");
                throw new APIException("===INVALID AUTH===");
        }

        return request;
    }

    private void applyParams(RequestSpecification request, Map<String, Object> queryParams, Map<String, String> pathParams) {

        if (queryParams != null) {
            request.queryParams(queryParams);
        }
        if (pathParams != null) {
            request.queryParams(pathParams);
        }
    }

    /**
     * This method is used to call GET APIs
     *
     * @param baseURL
     * @param endPoint
     * @param queryParams
     * @param pathParams
     * @param authType
     * @param contentType
     * @return it returns GET API call response
     */
    public Response get(String baseURL, String endPoint, Map<String, Object> queryParams, Map<String, String> pathParams, AuthType authType, ContentType contentType) {

        RequestSpecification request = setupRequest(baseURL, contentType, authType);
        applyParams(request, queryParams, pathParams);
        Response response = request.get(endPoint).then().spec(responseSpec200or404).extract().response();
        response.prettyPrint(); // write the response
        return response;
    }

    //post
    // T - means type >> it will take anyType in the parameters

    public <T> Response post(String baseURL, String endPoint, T body, Map<String, Object> queryParams,
                             Map<String, String> pathParams, AuthType authType, ContentType contentType) {

        RequestSpecification request = setupRequest(baseURL, contentType, authType);
        applyParams(request, queryParams, pathParams);
        Response response = request.body(body).post(endPoint).then().spec(responseSpec200or201).extract().response();
        response.prettyPrint();
        return response;

    }

    public Response post(String baseURL, String endPoint, File file, Map<String, Object> queryParams,
                         Map<String, String> pathParams, AuthType authType, ContentType contentType) {

        RequestSpecification request = setupRequest(baseURL, contentType, authType);
        applyParams(request, queryParams, pathParams);
        Response response = request.body(file).post(endPoint).then().spec(responseSpec201).extract().response();
        response.prettyPrint();
        return response;

    }

    public <T> Response put(String baseURL, String endPoint, T body, Map<String, Object> queryParams,
                            Map<String, String> pathParams, AuthType authType, ContentType contentType) {

        RequestSpecification request = setupRequest(baseURL, contentType, authType);
        applyParams(request, queryParams, pathParams);
        Response response = request.body(body).put(endPoint).then().spec(responseSpec200).extract().response();
        response.prettyPrint();
        return response;

    }

    public <T> Response delete(String baseURL, String endPoint, Map<String, Object> queryParams,
                               Map<String, String> pathParams, AuthType authType, ContentType contentType) {

        RequestSpecification request = setupRequest(baseURL, contentType, authType);
        applyParams(request, queryParams, pathParams);
        Response response = request.delete(endPoint).then().spec(responseSpec204).extract().response();
        response.prettyPrint();
        return response;

    }

    //Oauth2 token

    public Response post(String baseURL, String endPoint, String clientId, String grantType, String clientSecret, ContentType contentType) {
        Response response = RestAssured.given().contentType(contentType)
                .formParam("grant_type", grantType)
                .formParam("client_id", clientId)
                .formParam("client_secret", clientSecret)
                .post(baseURL + endPoint);

        response.prettyPrint();
        return response;

    }
}
