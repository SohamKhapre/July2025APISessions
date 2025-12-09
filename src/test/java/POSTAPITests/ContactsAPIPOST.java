package POSTAPITests;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ContactsAPIPOST {
	
	@Test
	public void createNewUserWithJSONPaylaod() {
		
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
		
		given().log().all()
		.header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODlhYTc4NGUxMDIxNTAwMTUzZTNlYTkiLCJpYXQiOjE3NTQ5NjYwNzV9.Nwfjp5BWyDxhswR8qTc6urjBH8sOcyz-BLI-t8Mvd78")
		.contentType(ContentType.JSON)
		.body("{\n"
				+ "    \"firstName\": \"TestDummy1002\",\n"
				+ "    \"lastName\": \"TestDummy1002\",\n"
				+ "    \"email\": \"TestDummy1002@gmail.com\",\n"
				+ "    \"phone\": \"9876543210\",\n"
				+ "    \"country\": \"India\",\n"
				+ "    \"city\": \"Pune\"\n"
				+ "}")
		
		.when().log().all()
		.post("/contacts")
		
		
		.then().log().all()
		.assertThat()
		
		.statusCode(201);
	}
	
	
	public String createRandomEmail() {
		return "testautomation" + System.currentTimeMillis() + "@hotmail.com";
	}
	
	public String createRandomFirstName() {
		return "First" + System.currentTimeMillis();
	}
	
	public String createRandomLastName() {
		return "Last" + System.currentTimeMillis();
	}
		
	
	@Test
	public void createNewUserWithJSONPaylaodRandomEmail() {
		
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
		
		
		String email = createRandomEmail();
		String firstName = createRandomFirstName();
		String lastName = createRandomLastName();
		
		given().log().all()
		.header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODlhYTc4NGUxMDIxNTAwMTUzZTNlYTkiLCJpYXQiOjE3NTQ5NjYwNzV9.Nwfjp5BWyDxhswR8qTc6urjBH8sOcyz-BLI-t8Mvd78")
		.contentType(ContentType.JSON)
		.body("{\n"
				+ "    \"firstName\": \""+firstName+"\",\n"
				+ "    \"lastName\": \""+lastName+"\",\n"
				+ "    \"email\": \""+email+"\",\n"
				+ "    \"phone\": \"9876543210\",\n"
				+ "    \"country\": \"India\",\n"
				+ "    \"city\": \"Pune\"\n"
				+ "}")
		
		.when()
		.post("/contacts")
		
		
		.then().log().all()
		.assertThat()
		
		.statusCode(201);
	}
	
	
	@Test
	public void createNewUserWithJSONFile() {
		
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
		
		given().log().all()
		.header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODlhYTc4NGUxMDIxNTAwMTUzZTNlYTkiLCJpYXQiOjE3NTQ5NjYwNzV9.Nwfjp5BWyDxhswR8qTc6urjBH8sOcyz-BLI-t8Mvd78")
		.contentType(ContentType.JSON)
		
		.body(new File ("./src/test/resources/JSONRequestPayloads/contactsAPI.json"))
		
		.when()
		.post("/contacts")
		
		
		.then().log().all()
		.assertThat()
		
		.statusCode(201);
	}
	
	@Test
	public void createNewUserWithJSONFileReplacement() throws IOException {
		
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
		
		String emailID = createRandomEmail();
		String firstname = createRandomFirstName();
		String lastName = createRandomLastName();
		
		//convert json file to string
		
		String jsonRequest = new String(Files.readAllBytes(Paths.get("./src/test/resources/JSONRequestPayloads/contactsAPI.json")));
		
		String updatedJSON = jsonRequest.replace("{{firstName}}", firstname)
										.replace("{{lastName}}", lastName)
										.replace("{{email}}", emailID);
		
		
		String userID = given().log().all()
		.header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODlhYTc4NGUxMDIxNTAwMTUzZTNlYTkiLCJpYXQiOjE3NTQ5NjYwNzV9.Nwfjp5BWyDxhswR8qTc6urjBH8sOcyz-BLI-t8Mvd78")
		.contentType(ContentType.JSON)
		
		.body(updatedJSON)
		
		.when()
		.post("/contacts")
		
		
		.then().log().all()
		.assertThat()
		
		.statusCode(201)
		
		.extract()
		.path("_id");
		
		System.out.println("User ID: " + userID);
		
	}

}
