package api.endpoints;

import static io.restassured.RestAssured.given;
import java.util.ResourceBundle;
import api.payload.User;
import io.restassured.response.Response;

public class UserEndpoint1 {

	public static String bearerToken = "ec53fdfc1d84ce8f171a7d573cb67d31502a91e9f5991f7ef6766cdfed99a963";

	public static ResourceBundle getUrl() {
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}

	public static Response createUser(User payload) {
	String	post_url=getUrl().getString("post_url");
		
		Response response = given().headers("Authorization", "Bearer " + bearerToken).contentType("application/json")
				.accept("application/json").body(payload).when().post(post_url);
		return response;
	}

	public static Response getUser(int id) {
		String	get_url=getUrl().getString("get_url");
		Response response = given().headers("Authorization", "Bearer " + bearerToken).pathParam("id", id).when()
				.get(get_url);
		return response;
	}

	public static Response updateUser(int id, User playload) {
		String	put_url=getUrl().getString("put_url");
		Response response = given().headers("Authorization", "Bearer " + bearerToken).contentType("application/json")
				.accept("application/json").pathParam("id", id).body(playload).when().put(put_url);
		return response;
	}

	public static Response deleteUser(int id) {
		String	delete_url=getUrl().getString("delete_url");
		Response response = given().headers("Authorization", "Bearer " + bearerToken).pathParam("id", id).when()
				.delete(delete_url);
		return response;
	}

}
