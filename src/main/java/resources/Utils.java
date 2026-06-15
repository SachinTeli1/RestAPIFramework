package resources;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utils {
	static RequestSpecification requestSpec;

	public RequestSpecification requestSpecification() throws IOException 
	{
		if (requestSpec == null) 
		{
			// To store all request and response logs
			PrintStream log = new PrintStream(new FileOutputStream("logging.txt"));

			requestSpec = new RequestSpecBuilder().setBaseUri(getGlobalValue("baseUrl")) // Fetch global value
					.addQueryParam("key", "qaclick123").setContentType(ContentType.JSON)
					.addFilter(RequestLoggingFilter.logRequestTo(log)) // Store request logs
					.addFilter(ResponseLoggingFilter.logResponseTo(log)) // Store response logs
					.build();

			return requestSpec;
		}
		return requestSpec;
	}

	
	public static String getGlobalValue(String key) throws IOException 
	{
		Properties prop = new Properties();

		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/resources/globalData.properties");

		prop.load(fis);
		return prop.getProperty(key);
	}
	
	
	public String getJsonPath(Response response, String key) 
	{
		String resp = response.asString();
		JsonPath js =  new JsonPath(resp);
		return js.get(key).toString();
	}
	
}
