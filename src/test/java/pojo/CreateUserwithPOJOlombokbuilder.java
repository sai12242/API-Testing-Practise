package pojo;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class CreateUserwithPOJOlombokbuilder {
	
	@Test
	public void createUserTest()
	{
		String Randomemail = "user" + System.currentTimeMillis() + "@test.com";
		
		UserLombok user=new UserLombok.UserLombokBuilder()
				.name("testuser")
				.email(Randomemail)
				.status("active")
				.gender("female").build();
					
		
		RestAssured.baseURI="https://gorest.co.in/";
		
					given().log().all()
		           .header("Authorization","Bearer 3ed6cb82d26fe02fa8bee6143b2d78b6a0b777d9ff192dcb18a6486f1613997a")
		           .contentType(ContentType.JSON)
		           .body(user)
		           .when()
		            .post("/public/v2/users")
		            .then().log().all()
		            .statusCode(201);
		
	}
}
