package BDDDemo;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;

public class Getcontacts {
	
	@BeforeMethod
	public void setup() {
		RestAssured.baseURI="https://gorest.co.in";
	}

	@Test
	public void getrequest() {
		
		RequestSpecification reqspec =	given()
															.header("Authorization", "Bearer b90f2b65bc5c73061fc9f5e22255a0daa2cf71c4ea075ccd433c9037f6b4f6db")
															.queryParam("status", "active")
															.queryParam("gender", "male")
															.when();
															
		Response res = reqspec.get("/public/v2/users");
		
		res.then().statusCode(200);
		System.out.println(res.statusLine());			
		res.prettyPrint();	
	}
	
	
	
}
