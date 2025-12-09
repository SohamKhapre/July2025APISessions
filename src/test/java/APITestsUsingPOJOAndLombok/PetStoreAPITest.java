package APITestsUsingPOJOAndLombok;

import org.testng.Assert;
import org.testng.annotations.Test;

import APITestsUsingPOJOAndLombok.Pet.Category;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.util.Arrays;
import java.util.List;

public class PetStoreAPITest {
	
	@Test
	public void petStoreAPITestUsingPOJOAndLombok() {
	
		RestAssured.baseURI = "https://petstore.swagger.io";
		
		Pet.Category category = new Pet.Category(101, "Dog");
		
		Pet.Tags tag1 = new Pet.Tags(1, "White");
		Pet.Tags tag2  =new Pet.Tags(2, "Black");
		
		List<Pet.Tags> tag = Arrays.asList(tag1, tag2);
		
		List<String> photoUrls = Arrays.asList("https://dog1pic.com", "https://dog2pic.com");
		
		
		Pet pet = new Pet(101, "Alex", "unavailable", category, tag, photoUrls);
		
		
		given().log().all()
		.contentType(ContentType.JSON)
		.body(pet)
		
		.when().log().all()
		.post("/v2/pet")
		
		.then().log().all()
		.assertThat()
		.statusCode(200);
		
	}
	
	@Test
	public void petStoreAPITestUsingBuilder() {
		
		RestAssured.baseURI = "https://petstore.swagger.io";
		
		Pet.Category category = Pet.Category.builder()
						.id(102)
						.name("Dog")
						.build();
		
		Pet.Tags tags1 = Pet.Tags.builder()
						.id(3)
						.name("Golden")
						.build();
							
		Pet.Tags tags2 = Pet.Tags.builder()
						.id(4)
						.name("White")
						.build();
		
		List<Pet.Tags> tags = Arrays.asList(tags1, tags2);
		
		List<String> photoUrls = Arrays.asList("https://dogpic3.com", "https://dogpic4.com");
		
		Pet pet = Pet.builder()
					.id(102)
					.name("Whiskey")
					.status("available")
					.category(category)
					.tags(tags)
					.photoUrls(photoUrls)
					.build();
		

		given().log().all()
		.contentType(ContentType.JSON)
		.body(pet)
		
		
		.when()
		.post("/v2/pet")
		
		
		.then().log().all()
		.assertThat()
		.statusCode(200);
		
		
	}
	
	@Test
	public void petStoreAPIAssertionsTest() {
	
		RestAssured.baseURI = "https://petstore.swagger.io";
		
		Pet.Category category = new Pet.Category(101, "Dog");
		
		Pet.Tags tag1 = new Pet.Tags(1, "White");
		Pet.Tags tag2  =new Pet.Tags(2, "Black");
		
		List<Pet.Tags> tag = Arrays.asList(tag1, tag2);
		
		List<String> photoUrls = Arrays.asList("https://dog1pic.com", "https://dog2pic.com");
		
		
		Pet pet = new Pet(101, "Alex", "unavailable", category, tag, photoUrls);
		
		
		Response response = given().log().all()
		.contentType(ContentType.JSON)
		.body(pet)
		
		.when().log().all()
		.post("/v2/pet");
		
		response.prettyPrint();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		JsonPath js = response.jsonPath();
				
		Assert.assertEquals(js.getInt("id"), pet.getId());
		Assert.assertEquals(js.getString("status"), pet.getStatus());
		Assert.assertEquals(js.getString("name"), pet.getName());
		
		Assert.assertEquals(js.getInt("category.id"), category.getId());
		Assert.assertEquals(js.getString("category.name"), category.getName());
	
		Assert.assertEquals(js.getList("photoUrls"), pet.getPhotoUrls());
		
//		Assert.assertEquals(js.getInt("tags[0].id"),pet.getTags().get(0).getId());
//		Assert.assertEquals(js.getInt("tags[1].id"),pet.getTags().get(1).getId());
//		
//		Assert.assertEquals(js.getString("tags[0].name"),pet.getTags().get(0).getName());
//		Assert.assertEquals(js.getString("tags[1].name"),pet.getTags().get(1).getName());

		for (int i=0; i<pet.getTags().size(); i++) {
			Assert.assertEquals(js.getInt("tags["+i+"].id"), pet.getTags().get(i).getId());
			Assert.assertEquals(js.getString("tags["+i+"].name"), pet.getTags().get(i).getName());
		}	
	}
}
