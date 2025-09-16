package com.qa.api.schema.tests;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.manager.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import qcom.qa.api.utils.SchemaValidator;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;

public class GoRestUserAPISchemaTest extends BaseTest {

    @Test
    public void getUsersAPISchemaTest() {

//        RestAssured.baseURI="https://gorest.co.in";
//
//        RestAssured.given().header("Authorization","Bearer 8e34160f56cedc2679ef7ff9cd423060ede3922891b8af36e29f22e67e4f12f5")
//                .when()
//                .get("/public/v2/users")
//                .then()
//                .assertThat()
//                .statusCode(200)
//                .and()
//                .body(matchesJsonSchemaInClasspath("getusersschema.json"));

        ConfigManager.set("bearer_token", "8e52366bfe287796cd5aa193239156272b90faf6e362a3089589731a967e2a93");

        Response response = restClient.get(BASE_URL_GOREST, GOREST_USERS_ENDPOINT, null, null, AuthType.BEARER_TOKEN, ContentType.ANY);
        Boolean value = SchemaValidator.validateSchema(response, "schema/getusersschema.json");

    }

}
