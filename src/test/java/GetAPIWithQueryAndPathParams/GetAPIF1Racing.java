package GetAPIWithQueryAndPathParams;

import java.util.HashMap;
import java.util.Map;

import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

public class GetAPIF1Racing {
	
	
	@Test
	public void GetAPIQueryAndPathParamsTest() {
		
		//https://api.jolpi.ca/ergast/f1/seasons
		
		RestAssured.baseURI = "https://api.jolpi.ca/ergast/f1";
		
		Map<String, String> pathParamsString = new HashMap<String, String>();
		
		pathParamsString.put("season", "seasons");
		pathParamsString.put("circuit", "circuits");
		pathParamsString.put("race", "races");
		pathParamsString.put("constructor", "constructors");
		pathParamsString.put("driver", "drivers");
		pathParamsString.put("result", "results");
		pathParamsString.put("sprint", "sprint");
		pathParamsString.put("qualifying", "qualifying");
		pathParamsString.put("pitstop", "pitstops");
		pathParamsString.put("lap", "laps");
		pathParamsString.put("driverstanding", "driverstandings");
		pathParamsString.put("constructorstanding", "constructorstandings");
		pathParamsString.put("status", "status");
		
		Map<String, Integer> pathParamsInteger = new HashMap<String, Integer>();

		pathParamsInteger.put("year", 2025);
		pathParamsInteger.put("round", 3);
		
		given().log().all()
		//.pathParam("year", pathParamsInteger.get("year"))
		//.pathParam("round", pathParamsInteger.get("round"))
		.pathParam("status", pathParamsString.get("status"))
		.when().log().all()
		//.get("/{year}/{round}/{lap}")
		//.get("/{year}/{constructorstanding}")
		.get("/{status}")
		
		.then().log().all()
		.assertThat()
		.statusCode(200)
		.statusLine("HTTP/1.1 200 OK")
		.and()
		.contentType(ContentType.JSON);
		
		
		
		
		
	}
	

}
