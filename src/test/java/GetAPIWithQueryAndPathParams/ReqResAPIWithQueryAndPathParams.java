package GetAPIWithQueryAndPathParams;

import static io.restassured.RestAssured.given;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class ReqResAPIWithQueryAndPathParams {
	
	@Test
	public void getAllUsersWithQueryAndPathParamsTest() {
		
		
		Map<String, String> pathParams = new HashMap<String,String>();
		
		pathParams.put("API", "api");
		pathParams.put("resource", "users");
		
		Map<String, Integer> queryParams = new HashMap<String, Integer>();
		queryParams.put("pages", 2);
		
		
		//https://reqres.in/api/users?page=2
		
		RestAssured.baseURI = "https://reqres.in/";
		
		given().log().all()
		.header("x-api-key", "reqres-free-v1")
		.pathParams(pathParams)
		.queryParams(queryParams)
		
		.when().log().all()
		.get("/{API}/{resource}")
		
		.then().log().all()
		.assertThat()
		
		.statusCode(200)
		.and()
		.contentType(ContentType.JSON);
	}

}
