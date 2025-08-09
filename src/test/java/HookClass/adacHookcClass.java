package HookClass;

import BaseClass.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class adacHookcClass extends BaseClass {
	@Before
    public void beforeScenario() {
        setup();       
    }

    @After
    public void afterScenario() {
        tearDown();   
    }
}

