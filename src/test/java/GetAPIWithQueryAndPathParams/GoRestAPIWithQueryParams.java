package GetAPIWithQueryAndPathParams;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.util.HashMap;
import java.util.Map;

public class GoRestAPIWithQueryParams {

	@Test
	public void queryParamsTest() {

		RestAssured.baseURI = "https://gorest.co.in";

		given().log().all()
				.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
				.queryParam("status", "inactive")
				.queryParam("gender", "male")
				.queryParam("name", "Fr.")

				.when().log().all()
				.get("/public/v2/users")

				.then().log().all()
				.assertThat()

				.statusCode(200)
				.and()
				.statusLine("HTTP/1.1 200 OK");
	}

	@Test
	public void queryParamsWithHashMap() {

		Map<String, String> queryParams = new HashMap<String, String>();

		queryParams.put("gender", "female");
		queryParams.put("status", "active");
		queryParams.put("name", "Kailash");

		RestAssured.baseURI = "https://gorest.co.in";

		given().log().all()
				.header("Authorization", "Bearer d0bf1714ac04c10dd2982e009d2dffe694a8e0b53af518cb7370e41e046a72f6")
				.queryParams(queryParams)

				.when().log().all()
				.get("/public/v2/users")

				.then().log().all()
				.assertThat()

				.statusCode(200)
				.and()
				.statusLine("HTTP/1.1 200 OK")
				.and()
				.contentType(ContentType.JSON);
	}

}
