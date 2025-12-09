package UserAPICallsWithPOJO;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

import org.testng.Assert;
import org.testng.annotations.Test;


import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class DeleteUserUsingPOJO {

	public String createRandomEmail() {
		return "testautomation" + System.currentTimeMillis() + "@hotmail.co.in";
	}
	
	@Test
	public void deleteUserUsingPOJO() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		String emailID = createRandomEmail();

		System.out.println("-------------------POST CALL---------------------");
		
		User user = new User("John", emailID, "male", "inactive");
		
		int userID = given().log().all()
		.headers("Authorization", "Bearer 85fb28188c5f5bf751048066f1e121f5dcce52d2a62e67a0696b042b95006c00")
		.contentType(ContentType.JSON)
		.body(user)
		
		.when().log().all()
		.post("public/v2/users")
		
		.then().log().all()
		.assertThat()
		.statusCode(201)
		.and()
		.contentType(ContentType.JSON)
		
		.extract()
		.path("id");
		
		
		System.out.println("User id is: " + userID);
		
		
		System.out.println("-------------------GET CALL---------------------");
		
		given().log().all()
		.headers("Authorization", "Bearer 85fb28188c5f5bf751048066f1e121f5dcce52d2a62e67a0696b042b95006c00")
		.contentType(ContentType.JSON)
		
		.when().log().all()
		.get("public/v2/users/" + userID)
		
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.and()
		.contentType(ContentType.JSON)
		
		
		.body("id", equalTo(userID))
		.body("email", equalTo(emailID))
		.body("gender", equalTo(user.getGender()))
		.body("name", equalTo(user.getName()))
		.body("status", equalTo(user.getStatus()));
		
		
		System.out.println("-------------------DELETE CALL---------------------");

		given().log().all()
		.header("Authorization", "Bearer 85fb28188c5f5bf751048066f1e121f5dcce52d2a62e67a0696b042b95006c00")
		.contentType(ContentType.JSON)
		
		.when().log().all()
		.delete("/public/v2/users/" + userID)
		
		.then().log().all()
		.assertThat()
		.statusCode(204)
		.and()
		.statusLine("HTTP/1.1 204 No Content");
		
		
		System.out.println("-------------------GET CALL---------------------");
		
		
		//String error = given().log().all()
		given().log().all()
		.header("Authorization", "Bearer 85fb28188c5f5bf751048066f1e121f5dcce52d2a62e67a0696b042b95006c00")
		.contentType(ContentType.JSON)
		
		.when().log().all()
		.get("public/v2/users/" + userID)
		
		.then().log().all()
		.assertThat()
		.statusCode(404)
		.and()
		.contentType(ContentType.JSON)
		.and()
		.statusLine("HTTP/1.1 404 Not Found")
		
		
		.body("message", equalTo("Resource not found"));
//		.extract()
//		.path("message");
//		
//		System.out.println("Message: " + error);
//		Assert.assertEquals(error, "Resource not found");
		
		
	
	}
}
