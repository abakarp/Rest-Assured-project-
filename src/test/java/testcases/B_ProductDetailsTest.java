package testcases;

import static io.restassured.RestAssured.given;
import org.testng.annotations.Test;
import java.io.*;
import utility.ConfigReader;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchema;
import org.apache.logging.log4j.LogManager;

import org.apache.logging.log4j.Logger;
public class B_ProductDetailsTest extends A_BaseTest {
	private static final Logger log = LogManager.getLogger(B_ProductDetailsTest.class);

	 @Test
	  void validateGetProductList()
	  {
		 log.debug("validate get Product List Test Case started successfully");
		 String path=System.getProperty("user.dir")+"\\src\\test\\resources\\productSchema.json";

	  given()
	  .filter(session)
	  .when()
	  .get(ConfigReader.get("getProduct.endpoint")) 
	  .then()
	  .statusCode(200)
	  .body(matchesJsonSchema (new
	  File(
	  path
	  )));
	  log.debug("validate get Product List Test Case terminated successfully");
	}	
}
