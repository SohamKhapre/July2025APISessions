package APITestsUsingPOJOAndLombok;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import static io.restassured.RestAssured.*;

import static org.hamcrest.Matchers.*;


public class FakeStoreAPITest {
	
	
	public String createRandomEmail() {
		return "testautomation" + System.currentTimeMillis() + "@opencart.com";
	}
	
	@Test
	public void fakeStoreAPITestUsingPOJOAndLombok() {
		
		RestAssured.baseURI = "https://fakestoreapi.com";
		
		String emailID = createRandomEmail();
		
		FakeUser.Geolocation geoLocation = new FakeUser.Geolocation("-37.3159", "81.1496");
		
		FakeUser.Name name = new FakeUser.Name("Test", "Tester");
		
		FakeUser.Address address = new FakeUser.Address("NY", "100 Ft Road", "9090", "1296-3874", geoLocation);
		
		FakeUser fakeUser = new FakeUser(emailID, "dummy", "dummy123", "1-570-236-7033", name, address);
		
		
		int userID = given().log().all()
		.contentType(ContentType.JSON)
		.body(fakeUser)
		
		.when()
		.post("/users")
		
		.then().log().all()
		.assertThat()
		.statusCode(201)
		
		.extract()
		.path("id");
		
		System.out.println("User ID created: " + userID);
	}
	
	@Test
	public void fakeStoreAPITestUsingBuilder() {
		
		RestAssured.baseURI = "https://fakestoreapi.com";
		String emailID = createRandomEmail();
		
		FakeUser.Geolocation geoLocation = FakeUser.Geolocation.builder()
											.lat("-37.3159")
											.longitude("81.1496")
											.build();
		
		FakeUser.Address address = FakeUser.Address.builder()
											.city("Manchester")
											.street("10th Avenue")
											.number("8080")
											.zipcode("1296-3834")
											.geoLocation(geoLocation)
											.build();
		
		FakeUser.Name name = FakeUser.Name.builder()
											.firstname("John")
											.lastname("Oliver")
											.build();
		
		FakeUser fakeUser = FakeUser.builder()
											.email(emailID)
											.username("protect")
											.password("protect@123")
											.phone("+44-483589589")
											.address(address)
											.name(name)
											.build();
		
		System.out.println("---------------------------POST CALL------------------------------");
		
		int userID = given().log().all()
		.contentType(ContentType.JSON)
		.body(fakeUser)
		
		.when()
		.post("/users")
		
		.then().log().all()
		.assertThat()
		.statusCode(201)
		
		.extract()
		.path("id");
		
		System.out.println("User ID: " + userID);
		
		System.out.println("---------------------------GET CALL------------------------------");
		
		given().log().all()
		.contentType(ContentType.JSON)
		
		.when()
		.get("/users/" + userID)
		
		.then().log().all()
		.assertThat()
		.statusCode(200)
		
		.body("id", equalTo(userID));
	}
	
	
	
	
	
	
	
	
	

}
