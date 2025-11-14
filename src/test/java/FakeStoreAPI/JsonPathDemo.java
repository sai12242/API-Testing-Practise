package FakeStoreAPI;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import java.util.List;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class JsonPathDemo {
	
	@Test
	public void getrequest() {
		
		RestAssured.baseURI="https://fakestoreapi.com";
		
		Response Rs = given().when().get("/products");
		
		JsonPath Jsbody =  Rs.jsonPath();
		
		List<String> allids = Jsbody.getList("id");
		System.out.println(allids);
		
		List<String> allrates = Jsbody.getList("rating.rate");
		System.out.println(allrates);
		
		List<Double> allprices =	Jsbody.getList("price");
		System.out.println(allprices);
		
		Rs.then().body("$.size()", equalTo(20));
		
		
		
	}
	
}
