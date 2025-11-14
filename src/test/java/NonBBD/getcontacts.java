package NonBBD;

import java.util.HashMap;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class getcontacts {
	
	@Test(enabled=false)
	public void getreq() {
		RestAssured.baseURI="https://gorest.co.in";
		
		RequestSpecification reqspec = RestAssured.given();
		
		 reqspec.header("Authorization", "Bearer b90f2b65bc5c73061fc9f5e22255a0daa2cf71c4ea075ccd433c9037f6b4f6db")
		 .queryParam("gender", "female");
		 
		 Response R1 = reqspec.get("/public/v2/users");
		System.out.println(R1.statusCode());
		R1.prettyPrint();
	}
	
	@Test
	public void getrequsingHmap() {
		
		HashMap<String, String> param = new HashMap<String, String>();
		param.put("gender", "female");
		param.put("status", "active");
		param.put("id", "8180587");
		
		
		RestAssured.baseURI="https://gorest.co.in";
	
		
		RequestSpecification reqspec = RestAssured.given();
		
		 reqspec.header("Authorization", "Bearer b90f2b65bc5c73061fc9f5e22255a0daa2cf71c4ea075ccd433c9037f6b4f6db")
		 .queryParams(param);
		 
		 Response R1 = reqspec.get("/public/v2/users");
		System.out.println(R1.statusCode());
		R1.prettyPrint();
		
	}


}
