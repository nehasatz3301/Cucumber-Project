package com.app.runner;

import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\PC\\Downloads\\ticket\\cucumber\\src\\test\\java\\adacFeature\\adacFeature.feature", glue={"com.adac.stepdefinition","HookClass"})

public class adacrunner {

}
