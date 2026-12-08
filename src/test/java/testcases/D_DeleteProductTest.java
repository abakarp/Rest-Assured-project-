package testcases;

import static io.restassured.RestAssured.given;
import utility.ConfigReader;
import org.testng.annotations.Test; 
import org.apache.logging.log4j.LogManager; 
import org.apache.logging.log4j.Logger;

public class D_DeleteProductTest extends A_BaseTest
{
	  @Test void validateDeleteProduct() {
		  

			 given() 
			 .filter(session)
			 .pathParam("cartId", cartId)
			 .when().delete(ConfigReader.get("deleteProductId.endpoint"))  
			 .then().statusCode(200);
			
	  }
	  @Test 
	  void validateReDeleteProduct() {
	  
	 given() 
	.filter(session)
	.pathParam("cartId",cartId)
	 .when().delete(ConfigReader.get("deleteProductId.endpoint"))
	 .then().statusCode(404); 

	  
	  }

}
