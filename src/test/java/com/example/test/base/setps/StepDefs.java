package com.example.test.base.setps;

import com.example.test.base.base.BaseApiTest;
import com.example.test.base.context.ScenarioContext;
import com.example.test.base.dao.Product;
import com.example.test.base.util.JsonAssert;
import com.example.test.base.util.JsonFileReader;
import groovy.util.logging.Slf4j;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.notNullValue;

@Slf4j
@ContextConfiguration
public class StepDefs {

    private static final Logger log = LoggerFactory.getLogger(StepDefs.class);
    @Autowired
    private BaseApiTest baseApiTest;
    @Autowired
    ScenarioContext scenarioContext;
    @Autowired
    JsonFileReader jsonReader;

    private final String endpoint="objects";

    @Given("Item is created123")
    public void a_item_is_created(DataTable table) {
        Map<String, Object> data = table.asMap(String.class, Object.class);
        String payload = jsonReader.jsonBuilder(data.get("fileName").toString(), data);


        String objects = baseApiTest.post(endpoint, payload).getBody().prettyPrint();
        scenarioContext.set("Body", objects);
        // Write code here that turns the phrase above into concrete actions
        //https://api.restful-api.dev/objects
    }

    @Given("User create an Object")
    public void a_item_is_createdWithMap(Map<String, Object> data) {
        String payload = jsonReader.jsonBuilder(data.get("fileName").toString(), data);
        Response response =baseApiTest.post(endpoint, payload);
        scenarioContext.set("response", response);
        scenarioContext.set("id", response.body().jsonPath().get("id"));

    }
    @Given("user sends invalid object {string}")
    public void a_item_is_createdWithMap(String fileName) {
        String payload = jsonReader.readJson(fileName);
        scenarioContext.set("response", baseApiTest.post(endpoint, payload));

    }

    @Then("a {int} response code is returned")
    public void a_response_code_is_returned(Integer expStatus) {
        Response response = scenarioContext.get("response", Response.class).orElseThrow();
        response.then().assertThat().statusCode(expStatus);
        // Write code here that turns the phrase above into concrete actions
    }

    @Then("verify new object created")
    public void a_is_created(Map<String, Object> params) {
        String endpoint = "objects/" + scenarioContext.get("id").get();
        Response response = baseApiTest.get(endpoint);
        System.out.println(response.body().prettyPrint());
        JsonAssert.verifyObject(response,params);
        // Write code here that turns the phrase above into concrete actions
    }
    @Then("User execute GetObjects API")
    public void getAllObjects() {
        baseApiTest.get(endpoint);
    }
    @Then("User execute GetObject by Id")
    @When("User execute GetObject for deleted item")

    public void getAllObjectById() {
        Response response= baseApiTest.get(endpoint +"/" + scenarioContext.get("id").get());
        scenarioContext.set("response", response);

    }

    @Then("User execute GetObject by Id {string}")
    public void getAllObjectById(String id) {

        Response response =baseApiTest.get(endpoint+"/"+id);
        scenarioContext.set("response", response);

        log.info(endpoint + "{}", response.body().prettyPrint());
        // Write code here that turns the phrase above into concrete actions
    }

    @Then("User execute delete Object")
    public void deletObjectById() {

        scenarioContext.set("response", baseApiTest.delete(endpoint +"/" + scenarioContext.get("id").get()));

    }

    @Then("verify response body")
    public void verifyBody() {
    // need to add code to verify all objects
        Response response = scenarioContext.get("response", Response.class).orElseThrow();
        System.out.println(response.body().prettyPrint());

    }
    @Then("response matches the schema {string}")
    public void verifyJsonSchema(String jsonSchema) {
        Response response = scenarioContext.get("response", Response.class).orElseThrow();
        System.out.println(response.body().prettyPrint());

        response.then().assertThat().body(matchesJsonSchemaInClasspath("schemas/"+ jsonSchema));
    }


    public void clearProducts(){
        Response response=baseApiTest.get(endpoint);
        List<Product> products=response.jsonPath().getList("", Product.class);
        products.forEach(product ->
                baseApiTest.delete(endpoint+"/"+ product.id()));
    }

    public void createBaseProduct()
    {
        Map<String,Object> data= new HashMap<>();
        data.put("name","DefaultProduct");
        data.put("price",1985.36);
        data.put("year",1969);
        data.put("cpu","Intel Core");
        data.put("disk","1 TB");
        baseApiTest.post(endpoint,jsonReader.jsonBuilder("createObject.json",data));
    }



}
