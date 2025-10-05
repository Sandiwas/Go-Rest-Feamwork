package api.test;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import com.github.javafaker.Faker;
import api.endpoints.UserEndpoint;
import api.payload.User;
import api.utilities.DataProviders;
import api.utilities.ExcelUtility;
import api.utilities.UserPayloadUtility;
import io.restassured.RestAssured;
import io.restassured.response.Response;

public class UserTest3 {

	public User userPlayload;
	Faker faker;
	ExcelUtility excel;
	List<Integer> userIds;

	@BeforeClass
	void setup() {
		RestAssured.useRelaxedHTTPSValidation(); // disables SSL certificate validation
		faker = new Faker();
		userIds = new ArrayList<Integer>();

	}

	@Test(priority = 1, dataProvider = "data", dataProviderClass = DataProviders.class)
	public void testCreateUser(String name, String gender, String status) throws IOException {

		userPlayload=UserPayloadUtility.generatePayload(name, gender, status);
		
		Response response = UserEndpoint.createUser(userPlayload);
		response.then().log().body();
		
		int id = response.jsonPath().getInt("id");
		Assert.assertEquals(response.getStatusCode(), 201);
		
		userIds.add(id);
		System.out.println(userIds);
		DataProviders.writeUserIdsToExcel(userIds);
	}

	@Test(priority = 2, dataProvider = "userId", dataProviderClass = DataProviders.class)
	public void testGetUser(int userId) {

		Response response = UserEndpoint.getUser(userId);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);
		System.out.println("Get Complete for ID: " + userId);

	}

	@Test(priority = 3, dataProvider = "userId", dataProviderClass = DataProviders.class)
	public void testUpdateUser(int userId) {

		userPlayload=UserPayloadUtility.updatedPayload();

		Response response = UserEndpoint.updateUser(userId, userPlayload);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 200);

	}

	@Test(priority = 4, dataProvider = "userId", dataProviderClass = DataProviders.class)
	public void testDeleteUser(int userId) {

		Response response = UserEndpoint.deleteUser(userId);
		response.then().log().body();
		Assert.assertEquals(response.getStatusCode(), 204);
	}
}
