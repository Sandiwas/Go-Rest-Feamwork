package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import api.endpoints.UserEndpoint1;
import api.payload.User;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserTest1 {
	
	User userPlayload;
	Faker faker;
	int id;

	@BeforeClass
	void setup() {

	  RestAssured.useRelaxedHTTPSValidation(); //disables SSL certificate validation
		
		faker = new Faker();
		userPlayload = new User();

		userPlayload.setName(faker.name().fullName());
		userPlayload.setGender(faker.options().option("male", "female"));
		userPlayload.setEmail(faker.internet().safeEmailAddress());
		userPlayload.setStatus(faker.options().option("active","inactive"));
	}

	@Test(priority = 1)
	public void testCreateUser() {

		Response response = UserEndpoint1.createUser(userPlayload);
		id = response.jsonPath().getInt("id");
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 201);
	}
	
	@Test(priority = 2)
	public void testGetUser() {
	
		Response response = UserEndpoint1.getUser(id);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority = 3)
	public void testUpdateUser() {
		
		userPlayload.setEmail(faker.internet().safeEmailAddress());
		userPlayload.setName(faker.name().fullName());
		userPlayload.setGender(faker.options().option("female","male"));
		
		Response response = UserEndpoint1.updateUser(id,userPlayload);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(),200);
	}
	
	@Test(priority = 4)
	public void testDeleteUser() {
		Response response = UserEndpoint1.deleteUser(id);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 204);
	}
}

