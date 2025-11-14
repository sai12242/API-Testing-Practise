package pojo;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import pojo.User;

import static io.restassured.RestAssured.*;

public class CreateUserwithPOJO {
	
	@Test
	public void createuser() {
		String Randomemail = "user" + System.currentTimeMillis() + "@test.com";
		
	    User user =new User("SAMCSpart2", Randomemail, "male", "active");
		
		RestAssured.baseURI="https://gorest.co.in/";
		
		given()
		.header("Authorization", "Bearer a9f44a78c50feda786cd7a412019cf722966b6676d4407eb7a8878fbce53e369")
		.header("Content-Type", "application/json")
		.body(user)
		.when()
		.post("/public/v2/users")
		.then()
		.statusCode(201);
		

	}
	

}
