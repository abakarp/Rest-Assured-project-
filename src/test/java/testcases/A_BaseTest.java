package testcases;

import static io.restassured.RestAssured.given;
import org.testng.annotations.*;
import utility.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.filter.session.SessionFilter;

public class A_BaseTest {

		protected static SessionFilter session;		
		protected static int cartId;

	    @BeforeTest
	    public void setup() {

	    	System.out.println("Executed Once**************");
	     session=new SessionFilter();
	        RestAssured.baseURI = ConfigReader.get("base.url");
	        login();
	        //System.out.println(ConfigReader.get("base.url"));
	    }
	    static void login()
	    {
	    	given()
			.header("Content-Type","application/json")
			.body("{\"email\":\"" + ConfigReader.get("username") +
	                "\",\"password\":\"" + ConfigReader.get("password") + "\"}")
			.filter(session)
			.when().post(ConfigReader.get("login.endpoint"));
	    }

	}


