package testcases;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
  import org.testng.annotations.Test;
 import io.restassured.response.Response;
  import utility.ConfigReader;
  import payloads.*;

public class C_AddProductTest extends A_BaseTest
{
	@Test 
	void addValidProductToCart() {

	 Response response= given()
	  .header("Content-Type","application/json")
	  .filter( session)
	  .body(AddProductToCartPayload.postCorrectItem()) 
	  .when() .post(ConfigReader.get("postProduct.endpoint")) 
	  .then() .statusCode(201)
	  .extract()
	  .response();

	cartId = response.jsonPath().getInt("cartId");
	System.out.println(cartId+"**");
	  
	  //IS THE PRODUCT WHICH IS ADDED SHOWING IN CART
	  	
	  given() .filter(session)  
		  .when() .get(ConfigReader.get("getCartDetail.endpoint"))
		  .then() .statusCode(200)
		   .body("cartId", hasItem(cartId));
	      
		
		 
	  
	  
	  }
	  
	  @Test void addInvalidProductToCart() {
	 
	  
	  given() .header("Content-Type","application/json")
	  .filter(session)
	  .body(AddProductToCartPayload.postIncorrectItem())
	  
	  .when() .post(ConfigReader.get("postProduct.endpoint"))
	  
	  .then() .statusCode(404);
	  
	  
	  
	  }
	 

}
