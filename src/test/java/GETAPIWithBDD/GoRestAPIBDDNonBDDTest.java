package GETAPIWithBDD;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Headers;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.List;

public class GoRestAPIBDDNonBDDTest {
	
	
	@Test
	public void getAllUsersTest() {
		
		//BDD + Non BDD
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		Response response = given().log().all()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.when().log().all()
		.get("/public/v2/users");
		
		System.out.println("Status Code: " + response.statusCode());
		System.out.println("Status Line: " + response.statusLine());
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("200 OK"));
		
		JsonPath js = response.jsonPath();
		List<Integer> idList = js.getList("id");
		
		for (int e : idList) {
			System.out.println("User ID: " + e);
			Assert.assertNotNull(idList);
		}
		
		List<String> userName = js.get("status");
		for (String e : userName) {
			System.out.println("User Name: " + e);
			Assert.assertNotNull(e);
		}
	}
	
	
	@Test
	public void getSingleUserTest() {
		
		//BDD + Non BDD
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		Response response = given().log().all()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.when().log().all()
		.get("/public/v2/users/8153037");
		
		System.out.println("Status Code: " + response.statusCode());
		System.out.println("Status Line: " + response.statusLine());
		
		Assert.assertEquals(response.statusCode(), 200);
		Assert.assertTrue(response.statusLine().contains("200 OK"));
		
		response.prettyPrint();
		
		Headers responseHeaders = response.getHeaders();
		
		System.out.println("Response Headers: " + responseHeaders);
		
		Assert.assertEquals(response.getHeader("Content-Type"), "application/json; charset=utf-8");
		
		//fetch the json response payload
		
		 JsonPath js = response.jsonPath();
		 
		 int userID = js.getInt("id");
		 System.out.println("User ID: " + userID);
		 
		 String status = js.getString("status");
		 System.out.println("User staus: " + status);
		 
		 String gender = js.getString("gender");
		 System.out.println("User gender: " + gender);
		 
		 
		 Assert.assertEquals(userID, 8153037);
		 Assert.assertEquals(status, "active");
		 Assert.assertEquals(gender, "female");
		 
		 
		 //Type casting approach
		 
		 int typeCastedUserID = (Integer)js.get("id");
		 System.out.println(typeCastedUserID);
	}
	
	
	@Test
	public void authErrorTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		String error = given().log().all()
		.header("Authorization", "Bearer adsdf")
		.when().log().all()
		.get("/public/v2/users")
		.then().log().all()
		.assertThat()
		.statusCode(401)
		.statusLine("HTTP/1.1 401 Unauthorized")
		.extract()
		.path("message");
		
		System.out.println("Error Message: " + error);
		Assert.assertEquals(error, "Invalid token");
	}
}
