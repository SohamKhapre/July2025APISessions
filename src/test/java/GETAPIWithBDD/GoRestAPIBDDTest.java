package GETAPIWithBDD;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class GoRestAPIBDDTest {

	@Test

	public void getAllUsersTest() {

		RestAssured.baseURI = "https://gorest.co.in";
		given().log().all()
			.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.when().log().all()
			.get("/public/v2/users")
		.then().log().all()
			.assertThat()
			.statusCode(200)
			.and()
			.statusLine("HTTP/1.1 200 OK");
	}
	
	@Test

	public void getSingleUserTest() {
		
		System.out.println("*******************************************");
		
		RestAssured.baseURI = "https://gorest.co.in";
		given().log().all()
			.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.when().log().all()
			.get("/public/v2/users/8153037")
		.then().log().all()
			.assertThat()
			.statusCode(200)
			.and()
			.statusLine("HTTP/1.1 200 OK")
			.and()
			.contentType(ContentType.JSON);
			
		System.out.println("*******************************************");
	}
	
	@Test

	public void authTest() {
		
		System.out.println("*******************************************");
		
		RestAssured.baseURI = "https://gorest.co.in";
		given().log().all()
			.header("Authorization", "Bearer abc")
		.when().log().all()
			.get("/public/v2/users")
		.then().log().all()
			.assertThat()
			.statusCode(401)
			.and()
			.statusLine("HTTP/1.1 401 Unauthorized");
		
		System.out.println("*******************************************");
	}

}
