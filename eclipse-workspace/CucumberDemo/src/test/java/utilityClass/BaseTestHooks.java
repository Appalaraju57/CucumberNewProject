package utilityClass;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class BaseTestHooks {

    @Before
    public void setUp() {
        DriverFactory.initDriver();
    }

    @After
    public void tearDown() {
    	DriverFactory.quitDriver();
    }
}