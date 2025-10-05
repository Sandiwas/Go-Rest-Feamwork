package api.endpoints;

import static io.restassured.RestAssured.given;
import api.payload.User;
import io.restassured.response.Response;

public class UserEndpoint {

	public static String bearerToken = "ec53fdfc1d84ce8f171a7d573cb67d31502a91e9f5991f7ef6766cdfed99a963";

	public static Response createUser(User payload) {
		Response response = given()
				.headers("Authorization", "Bearer " + bearerToken)
				.contentType("application/json")
				.accept("application/json").body(payload)
				.when().post(Routes.post_url);
		return response;
	}
	
	public static Response getUser(int id) {
		Response response = given().headers("Authorization", "Bearer " + bearerToken).pathParam("id",id)
				.when().get(Routes.get_url);
		return response;
	}
	
	public static Response updateUser(int id,User playload) {
		Response response = given()
				.headers("Authorization", "Bearer " + bearerToken)
				.contentType("application/json")
				.accept("application/json").pathParam("id", id)
				.body(playload)
				.when().put(Routes.put_url);
		return response;
	}
	
	public static Response deleteUser(int id) {
		Response response = given().headers("Authorization", "Bearer " + bearerToken).pathParam("id", id)
				.when().delete(Routes.delete_url);
		return response;
	}


}
