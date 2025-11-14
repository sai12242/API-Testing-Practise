package BDDDemo;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PostCreateuser {
	

	@BeforeMethod
	public void setup() {
		RestAssured.baseURI="https://gorest.co.in";
	}

	@Test
	public void getrequest() throws IOException {
		
		String jsoninput = new String(Files.readAllBytes(Paths.get("src\\test\\resources\\Testdata\\Jsons\\user.json")));
	
		String email = "user" + System.currentTimeMillis() + "@test.com";
		
		String updatedjsoninput =	jsoninput.replace("{{Email}}", email);
		
		Response rs = given()
								.header("Authorization", "Bearer a9f44a78c50feda786cd7a412019cf722966b6676d4407eb7a8878fbce53e369")
								.contentType(ContentType.JSON)
								.body(updatedjsoninput)
								.when()
								.post("/public/v2/users");
		
		rs.then().log().all();
								
	
	}
	
	

}
