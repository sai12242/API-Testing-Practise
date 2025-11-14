package jayway;

import org.testng.annotations.Test;

import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.ReadContext;

import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class jsonjaywaydemo {
	
	
	@Test
	public void fakestoreapi()
	{
		RestAssured.baseURI="https://fakestoreapi.com";
		
		Response resp =given().when().get("/products");		
		String responsebody =resp.getBody().asString();
		ReadContext  context = JsonPath.parse(responsebody);
		List<String> bicycle=context.read("$..category");
		System.out.println(bicycle);
		
			
	}

}
