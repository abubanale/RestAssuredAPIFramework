package com.qa.api.products.tests;

import com.qa.api.base.BaseTest;
import com.qa.api.constants.AuthType;
import com.qa.api.pojo.Product;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import qcom.qa.api.utils.JsonUtils;

public class ProductAPITest extends BaseTest {

    @Test
    public void getProductsTest() {

        Response response = restClient.get(BASE_URL_PRODUCTS, PRODUCTS_ENDPOINT, null, null, AuthType.NO_AUTH, ContentType.JSON);
        Assert.assertEquals(response.statusCode(), 200);
        //Deserialization: Json array to Pojo

        Product[] product = JsonUtils.deserialize(response, Product[].class);

        for (Product p : product) {
            System.out.println(p.getId());
            System.out.println(p.getCategory());
            System.out.println(p.getDescription());
            System.out.println(p.getImage());
            System.out.println(p.getTitle());
            System.out.println(p.getPrice());

            System.out.println(p.getRating().getRate());
            System.out.println(p.getRating().getCount());

        }

    }


}
