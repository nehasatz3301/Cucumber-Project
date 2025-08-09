package com.app.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions (features="C:\\Users\\Grace\\Selenium\\cucumber\\src\\test\\java\\FeatureCucumber" , glue="com.app.stepdefinition")
public class runner {
}
