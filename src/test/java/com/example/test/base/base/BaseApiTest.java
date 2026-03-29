package com.example.test.base.base;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import static io.restassured.RestAssured.given;

@Component
public class BaseApiTest {

    @Value("${api.base-uri}")
    private String baseUri;

    @Value("${api.auth-base-uri}")
    private String authBaseUri;

    @Value("${api.x-api-key}")
    private String apiKey;


    public RequestSpecification request(){
        return  given()
                .relaxedHTTPSValidation()
                .baseUri(authBaseUri)
                .filters(new RequestLoggingFilter(), new ResponseLoggingFilter())
                .header("x-api-key",apiKey)
                .header("Content-Type","application/json");
    }
    public Response get(String endPoint){
        return request()
                .when()
                .get(endPoint)
                .then()
                .extract()
                .response();
    }

    public Response post(String endPoint, String payLoad){
        return request()
                .body(payLoad)
                .when()
                .post(endPoint)
                .then()
                .extract()
                .response();
    }

    public Response patch(String endPoint, String payLoad){
        return request()
                .body(payLoad)
                .when()
                .patch(endPoint)
                .then()
                .extract()
                .response();
    }

    public Response put(String endPoint, String payLoad){
        return request()
                .body(payLoad)
                .when()
                .put(endPoint)
                .then()
                .extract()
                .response();
    }

    public Response delete(String endPoint){
        return request()
                .when()
                .delete(endPoint)
                .then()
                .extract()
                .response();
    }

}
