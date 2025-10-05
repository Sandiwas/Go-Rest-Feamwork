package api.test;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;

import api.endpoints.UserEndpoint;
import api.payload.User;
import api.utilities.DataProviders;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserTest2 {
	
	public User userPlayload;
	Faker  faker;
    List<Integer> userIds = new ArrayList<Integer>(); // store all created IDs
	
    @BeforeClass
	void setup() {
	  RestAssured.useRelaxedHTTPSValidation(); //disables SSL certificate validation
	  faker=new Faker();
	}

	@Test(priority = 1,dataProvider ="data",dataProviderClass = DataProviders.class)
	public void testCreateUser(String name,String gender,String status) {

		userPlayload = new User();

		userPlayload.setName(name);
		userPlayload.setGender(gender);
		userPlayload.setEmail(faker.internet().safeEmailAddress());
		userPlayload.setStatus(status);
		
		Response response = UserEndpoint.createUser(userPlayload);
		response.then().log().body();
	    int	id=response.jsonPath().getInt("id");
	    userIds.add(id);
		Assert.assertEquals(response.getStatusCode(), 201);	
		System.out.println(userIds);
	}
	
	@Test(priority = 2)
	public void testGetUser() {
		  for (int id : userIds) {
	            Response response = UserEndpoint.getUser(id);

		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
        System.out.println("Get Complete for ID: " + id);
        }
	}
	
	@Test(priority = 3)
	public void testUpdateUser() {
		  for (int id : userIds) {    
		userPlayload.setEmail(faker.internet().safeEmailAddress());
		userPlayload.setName(faker.name().fullName());
		userPlayload.setGender(faker.options().option("male","female"));
	
		Response  response= UserEndpoint.updateUser(id,userPlayload);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(),200);
	}
	}
	
    @Test(priority = 4)
	public void testDeleteUser() {
    	for (int id : userIds) {
		Response response = UserEndpoint.deleteUser(id);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 204);
	}
    }
}

