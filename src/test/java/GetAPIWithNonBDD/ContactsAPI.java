package GetAPIWithNonBDD;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ContactsAPI {
	
	@Test
	public void getAllContactsNonBDDTest() {
		
		RestAssured.baseURI = "https://thinking-tester-contact-list.herokuapp.com";
		
		RequestSpecification request = RestAssured.given().log().all();
		request.header("Authorization", "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODlhYTc4NGUxMDIxNTAwMTUzZTNlYTkiLCJpYXQiOjE3NTQ5NjYwNzV9.Nwfjp5BWyDxhswR8qTc6urjBH8sOcyz-BLI-t8Mvd78");
		
		Response response = request.get("/contacts");
		
		
		int statusCode = response.statusCode();
		String statusLine = response.statusLine();
		
		System.out.println("Status Code: " + statusCode);
		System.out.println("Status Line: " + statusLine);
		
		response.prettyPrint();
		
		
		List<Header> headersList = response.headers().asList();
		
		System.out.println("Total number of headers: " + headersList.size());
		
		
		for (Header e : headersList) {
			String headerName = e.getName();
			String headerValue = e.getValue();
			System.out.println(headerName + " : " + headerValue);
		}
		
		Assert.assertEquals(statusCode, 200);
		Assert.assertEquals(statusLine, "HTTP/1.1 200 OK");
	}

}
