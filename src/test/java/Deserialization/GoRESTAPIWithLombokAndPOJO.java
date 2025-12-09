package Deserialization;

import static io.restassured.RestAssured.given;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GoRESTAPIWithLombokAndPOJO {
	
	public String randomEmail() {
		return "testapi" + System.currentTimeMillis() + "@hotmail.com";
	}
	
	@Test
	public void deserializtionGETCallTest() {
		
		System.out.println("-------------------------------POST CALL------------------------------------");
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		String email = randomEmail();
		GoRestUser user = new GoRestUser(null, "John", email, "male", "inactive");
		
		Integer userID = given().log().all()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.contentType(ContentType.JSON)
		.body(user)
		
		.when().log().all()
		.post("/public/v2/users/")
		
		.then()
		.assertThat()
		.statusCode(201)
		.contentType(ContentType.JSON)
		
		.extract()
		.path("id");
		
		System.out.println("User ID --> " + userID);
		
		System.out.println("-------------------------------GET CALL------------------------------------");
		
		Response response = given().log().all()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.contentType(ContentType.JSON)
		
		.when().log().all()
		.get("/public/v2/users/" + userID);
		
		response.prettyPrint();
		
		
		//Deserialization: JSON to POJO (java object) 
		
		ObjectMapper mapper = new ObjectMapper();
		
		try {
			GoRestUser userResponse = mapper.readValue(response.body().asString(), GoRestUser.class);
			
			//new object "userResponse"created for the GoRestUser class
			
			Assert.assertEquals(userResponse.getId(), userID);
			
			Assert.assertEquals(userResponse.getEmail(), user.getEmail());
			Assert.assertEquals(userResponse.getGender(), user.getGender());
			Assert.assertEquals(userResponse.getName(), user.getName());
			Assert.assertEquals(userResponse.getStatus(), user.getStatus());
			
		} catch (JsonMappingException e) {
			e.printStackTrace();
		} catch (JsonProcessingException e) {
			e.printStackTrace();
		}
	}
}
