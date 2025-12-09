package POSTAPITests;

import org.testng.annotations.Test;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class GoRESTPOSTAPI {
	
	@Test
	public void createUserWithJSONPayload() {
		
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.contentType(ContentType.JSON)
		.body("{\n"
				+ "    \"name\": \"Tester_2025\",\n"
				+ "    \"gender\": \"male\",\n"
				+ "    \"email\": \"tester_202599@openart.com\",\n"
				+ "    \"status\": \"active\"\n"
				+ "}")
		
		.when().log().all()
		.post("/public/v2/users")
		
		.then().log().all()
		.assertThat()
		.statusCode(201);
	}
	
	public String randomEmail() {
		return "testautomation" + System.currentTimeMillis() + "@blondmail.com";
	}
	
	@Test
	public void createUserWithJSONPayloadRamdomEmail() {
		
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		String emailID = randomEmail();
		
		given().log().all()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.contentType(ContentType.JSON)
		.body("{\n"
				+ "    \"name\": \"Tester_2025\",\n"
				+ "    \"gender\": \"male\",\n"
				+ "    \"email\": \""+emailID+"\",\n"
				+ "    \"status\": \"active\"\n"
				+ "}")
		
		.when().log().all()
		.post("/public/v2/users")
		
		.then().log().all()
		.assertThat()
		.statusCode(201);
	}
	
	@Test
	public void createUserWithJSONFile() {
		
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		given().log().all()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.contentType(ContentType.JSON)
		.body(new File ("./src/test/resources/JSONRequestPayloads/gorestAPI.json"))
		
		.when().log().all()
		.post("/public/v2/users")
		
		.then().log().all()
		.assertThat()
		.statusCode(201);
	}
	
	@Test
	public void createUserWithJSONFileEmailReplacement() throws IOException {
		
		
		RestAssured.baseURI = "https://gorest.co.in";
		
		String emailID = randomEmail();
		
		//convert json to String
		String json = new String(Files.readAllBytes(Paths.get("./src/test/resources/JSONRequestPayloads/gorestAPI.json")));
		
		//replce the email in the String
		String updatedJSON = json.replace("{{email}}", emailID);
		
		given().log().all()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.contentType(ContentType.JSON)
		.body(updatedJSON)
		
		.when().log().all()
		.post("/public/v2/users")
		
		.then().log().all()
		.assertThat()
		.statusCode(201);
	}

}
