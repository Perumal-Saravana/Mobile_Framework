package org.perumal.tests;

import org.perumal.TestUtils.BaseTest;
import org.perumal.framework.pageobjects.FormPage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class FormPageTest extends BaseTest {

    @Test(dataProvider="getData" , groups = {"Smoke"})
    public void FillForm (HashMap<String,String> input)
    {
        FormPage formPage = new FormPage(driver);
        formPage.setNameField(input.get("name"));
        formPage.setGender(input.get("gender"));
        formPage.setCountrySelection(input.get("country"));
    }

    @BeforeMethod(alwaysRun = true)
    public void presetup(){
        FormPage formPage = new FormPage(driver);
        formPage.setActivity();
    }

    @DataProvider
    public Object[][] getData() throws IOException {
        List<HashMap<String,String>> data = getJsonData(System.getProperty("user.dir") + "//src//test//java//resources//testData//eCommerce.json");
        return new Object[][] { {data.get(0)}, {data.get(1)} };
    }
}