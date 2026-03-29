package com.example.test.base.util;

import io.cucumber.java.sl.In;
import io.restassured.response.Response;

import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class JsonAssert {


    public static void verifyObject(Response response, Map<String, Object> params) {


        for (var entry : params.entrySet()) {
            Object actual= response.jsonPath().get(entry.getKey());
            Object covertedExp= convertToActualType(actual,entry.getValue());
            assertThat("Field mismatch "+entry.getKey(),actual, equalTo(covertedExp));

        }
        response.then().assertThat()
                .body("data", notNullValue());


    }

    private static Object convertToActualType(Object actual,Object expected) {

        if (actual instanceof Integer) return Integer.parseInt(expected.toString());
        if (actual instanceof Double) return Double.parseDouble(expected.toString());
        if (actual instanceof Float) return Float.parseFloat(expected.toString());
        if (actual instanceof Long) return Long.parseLong(expected.toString());
        return expected.toString();
    }
}
