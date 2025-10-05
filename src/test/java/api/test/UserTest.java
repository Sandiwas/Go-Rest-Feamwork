package api.test;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import api.endpoints.UserEndpoint;
import api.payload.User;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserTest {
	public Logger logger;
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
	    logger=LogManager.getLogger(this.getClass());
	}

	@Test(priority = 1)
	public void testCreateUser() {
		logger.info("********** testCreateUser user start ***************");

		Response response = UserEndpoint.createUser(userPlayload);
		id = response.jsonPath().getInt("id");
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 201);
		logger.info("********** testCreateUser Completed  ***************");

	}
	
	@Test(priority = 2)
	public void testGetUser() {
		logger.info("********** testGetUser user start ***************");

		Response response = UserEndpoint.getUser(id);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
		logger.info("********** testGetUser Completed  ***************");

	}
	
	@Test(priority = 3)
	public void testUpdateUser() {
		logger.info("********** testUpdateUser user start ***************");

		userPlayload.setEmail(faker.internet().safeEmailAddress());
		userPlayload.setName(faker.name().fullName());
		userPlayload.setGender(faker.options().option("female","male"));
		
		Response response = UserEndpoint.updateUser(id,userPlayload);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(),200);
		logger.info("**********  testUpdateUser Completed ***************");

	}
	
	@Test(priority = 4)
	public void testDeleteUser() {
		logger.info("********** testDeleteUser user start ***************");

		Response response = UserEndpoint.deleteUser(id);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 204);
		logger.info("**********  testDeleteUser Completed ***************");

	}
}

