package com.example.test.base.config;

import com.example.test.base.ApiTestApp;
import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@CucumberContextConfiguration
@SpringBootTest(classes = ApiTestApp.class,
webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class cucumberSpringconfig {

}
