package CreateAUserAPITest;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.equalTo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CreateUserAPITest {
	
	
	public String createRandomEmail() {
		return "testautomation" + System.currentTimeMillis() + "@hotmail.co.in";
	}
	
	
	@Test
	public void createUserWithPOST() throws IOException {
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		String emailID = createRandomEmail();
		
		
		String json = new String(Files.readAllBytes(Paths.get("./src/test/resources/JSONRequestPayloads/gorestAPI.json")));
		String updatedJSON = json.replace("{{email}}", emailID);
		
		
		System.out.println("-------------------POST CALL---------------------");
		
		int userID = given().log().all()
		.header("Authorization", "Bearer 85fb28188c5f5bf751048066f1e121f5dcce52d2a62e67a0696b042b95006c00")
		.contentType(ContentType.JSON)
		.body(updatedJSON)

		.when().log().all()
		.post("/public/v2/users")
		
		.then().log().all()
		.assertThat()
		
		.statusCode(201)
		.and()
		.contentType(ContentType.JSON)
		
		.extract()
		.path("id");
		
		System.out.println("User ID: " + userID);
		
		System.out.println("-------------------GET CALL---------------------");
		
		
		given().log().all()
		.header("Authorization", "Bearer 85fb28188c5f5bf751048066f1e121f5dcce52d2a62e67a0696b042b95006c00")
		.contentType(ContentType.JSON)
		
		.when().log().all()
		.get("public/v2/users/"+userID)
		
		.then().log().all()
		.assertThat()
		
		.statusCode(200)
		.and()
		.body("id", equalTo(userID))
		.body("name", equalTo("Tester_2025"))
		.body("email", equalTo(emailID))
		.body("status", equalTo("active"));
	
	}

}
