package com.example.test.base.hooks;

import com.example.test.base.context.ScenarioContext;
import com.example.test.base.setps.StepDefs;
import groovy.util.logging.Slf4j;
import io.cucumber.java.After;
import io.cucumber.java.AfterAll;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeAll;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

@Slf4j
public class Hooks {
    private static final Logger log = LoggerFactory.getLogger(Hooks.class);

    @Autowired
    ScenarioContext scenarioContext;
    @Autowired
    StepDefs stepDefs;
    @BeforeAll
    public static void beforeAll(){
    log.info("started test..");
    }
    @Before("@ProductSetup")
    public void createProduct(){
        log.info("creating product...");
        stepDefs.createBaseProduct();

    }

    @After("@ClearProduct")
    public void deleteProducts(){
        log.info("deleting products...");
        stepDefs.clearProducts();
    }

}
