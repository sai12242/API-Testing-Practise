package pojo;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class updateUserwithPOJOlombok {
	
	@Test
	public void createUserTest()
	{
		
		UserLombokforpatch user=new UserLombokforpatch();
		user.setStatus("active");
		
		RestAssured.baseURI="https://gorest.co.in/";
		
					given().log().all()
		           .header("Authorization","Bearer a9f44a78c50feda786cd7a412019cf722966b6676d4407eb7a8878fbce53e369")
		           .contentType(ContentType.JSON)
		           .body(user)
		           .when()
		            .patch("/public/v2/users/8230126")
		            .then().log().all()
		            .statusCode(200);
		
	}
}
