package Deserialization;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class createandupdateuser {
	
	@Test
	public void createandupdateuser() throws JsonMappingException, JsonProcessingException {
		
		String Randomemail = "user" + System.currentTimeMillis() + "@test.com";
		UserlombokDeserialization body =new UserlombokDeserialization.UserlombokDeserializationBuilder()
																.email(Randomemail)
																.name("Batman")
																.gender("Male")
																.status("active")
																.build();
		RestAssured.baseURI="https://gorest.co.in/";
		
		Integer userid =given().log().all()
       .header("Authorization","Bearer a9f44a78c50feda786cd7a412019cf722966b6676d4407eb7a8878fbce53e369")
       .contentType(ContentType.JSON)
       .body(body)
       .when()
        .post("/public/v2/users")
        .then()
        .statusCode(201)
        .extract()
        .path("id");
		
		System.out.println("Post operation is done");
		
		
		Response response =	given()
		.header("Authorization","Bearer a9f44a78c50feda786cd7a412019cf722966b6676d4407eb7a8878fbce53e369")
		.when()
		.get("/public/v2/users/"+userid);
		
		System.out.println("get operation is in-progress");
		
		ObjectMapper mapper =	new ObjectMapper();
		UserlombokDeserialization	 deserialresponse =	mapper.readValue(response.body().asString(), UserlombokDeserialization.class);
		System.out.println(deserialresponse);
	
		
	}

}
