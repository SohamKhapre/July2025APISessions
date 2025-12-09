package GetAPIWithQueryAndPathParams;

import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

public class GoRestAPIWithPathParams {
	
	
	@Test
	public void pathParamsTest() {
		
		RestAssured.baseURI = "https://gorest.co.in";

		given().log().all()
		.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
		.pathParam("userID", "7765367")
		
		.when().log().all()
		.get("/public/v2/users/{userID}")
		
		.then().log().all()
		.assertThat()
		
		.statusCode(200)
		.and()
		.contentType(ContentType.JSON);
		
	}

}
