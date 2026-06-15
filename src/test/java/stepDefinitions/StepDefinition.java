package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import java.io.IOException;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.SourceAPI;
import resources.TestDataBuild;
import resources.Utils;

public class StepDefinition extends Utils
{
	RequestSpecification requestSpec;
	Response response;
	ResponseSpecification responseSpec;
	RequestSpecification request;
	
	static String placeId;
	
	TestDataBuild data = new TestDataBuild();

	@Given("AddPlace Payload with {string}, {string}, {string}")
	public void add_place_payload_with(String Name, String Address, String Language) throws IOException
	{
		//Added requestSpecification method from Utils class
		request = given().spec(requestSpecification()).body(data.addPlacePayload(Name, Address, Language));
	}

	@When("User calls {string} with {string} http request")
	public void user_calls_with_http_request(String getAPIResource, String method) 
	{
		SourceAPI resourceAPI = SourceAPI.valueOf(getAPIResource);
		System.out.println(resourceAPI.getAPIResource());
		
		responseSpec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		
		if(method.equalsIgnoreCase("POST"))
			response = request.when().post(resourceAPI.getAPIResource());
		else if (method.equalsIgnoreCase("GET"))
			response = request.when().get(resourceAPI.getAPIResource());
		else if (method.equalsIgnoreCase("DELETE"))
			response = request.when().delete(resourceAPI.getAPIResource());		
	}

	@Then("The API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(Integer status) 
	{
		assertEquals(200, response.getStatusCode());
	}

	@And("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String expectedValue) 
	{
		assertEquals(getJsonPath(response, keyValue), expectedValue);
	}
	
	@Then("verify place_Id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String resourse) throws IOException 
	{
		placeId = getJsonPath(response, "place_id");
		request = given().spec(requestSpecification()).queryParam("place_id", placeId);
		
		user_calls_with_http_request(resourse,"GET");
		String  actualName = getJsonPath(response, "name");
		assertEquals(actualName, expectedName);
	}
	
	@Given("DeletePlace Payload")
	public void delete_place_payload() throws IOException {
		request = given().spec(requestSpecification()).body(data.deletePlacePayload(placeId));
	}
	
}
