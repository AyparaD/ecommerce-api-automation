package api;

import io.qameta.allure.testng.AllureTestNg;
import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Listeners;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

@Listeners({AllureTestNg.class})
public class BaseTest {

    @BeforeClass
    public void setup() throws IOException {

        Properties properties = new Properties();

        FileInputStream file = new FileInputStream(
                "src/test/resources/config.properties"
        );

        properties.load(file);
        file.close();

        RestAssured.baseURI = properties.getProperty("base.url");
    }
}
