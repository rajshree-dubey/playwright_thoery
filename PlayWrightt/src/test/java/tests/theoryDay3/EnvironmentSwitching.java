package tests.theoryDay3;

import base.BaseTest;
import org.testng.annotations.Test;
import utils.ConfigReader;

public class EnvironmentSwitching extends BaseTest {

    //Config-driven automation ✅

    @Test
    public void useConfigfile(){
        page.navigate(ConfigReader.get("baseUrl")+"/login");
        page.fill("username", ConfigReader.get("username"));
        page.fill("password", ConfigReader.get("password"));


    }
}
