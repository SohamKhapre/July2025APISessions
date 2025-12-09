package UserAPICallsWithPOJO;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class CreateUserUsingPOJO {
	
	public String createRandomEmail() {
		return "testautomation" + System.currentTimeMillis() + "@hotmail.co.in";
	}
	
	@Test
	public void createUserWithPOJO() {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		String emailID = createRandomEmail();

		System.out.println("-------------------POST CALL---------------------");
		
		User user = new User("Tester", emailID, "male", "inactive");

		int userID = given().log().all()
		.headers("Authorization", "Bearer 85fb28188c5f5bf751048066f1e121f5dcce52d2a62e67a0696b042b95006c00")
		.contentType(ContentType.JSON)
		
		//auto serialization - java object to json conversion by jackson databind library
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
		
		.when().log().all()
		.get("/public/v2/users/" + userID)
		
		.then().log().all()
		.statusCode(200)
		.and()
		.contentType(ContentType.JSON)
		
		.body("id", equalTo(userID))
		.body("name", equalTo(user.getName()))
		.body("gender", equalTo(user.getGender()))
		.body("email", equalTo(emailID))
		.body("status", equalTo(user.getStatus()));
	
	}
	

}
