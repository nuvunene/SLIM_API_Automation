package api.EndPoints;
import static io.restassured.RestAssured.*;

import java.util.List;

import api.PayLoad.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
public class Nac_UserEndPoinits {

	
	
	public static Response createUser(User payload) {
	      Response response=given()
	      .contentType(ContentType.JSON)
	      .accept(ContentType.JSON)
	      .body(payload)
	      .when()
	       .post(Nac_Routes.postuUrl);
	     return response;
	}
	public static Response getUser(String userName) {
		
		Response response = given()
		  .pathParam("username", userName)
		  .when()
		  .get(Nac_Routes.getUrl);
		return response;
		
	}
	public static Response updateUser(String userName,User payload) {
	      Response response=given()
	      .contentType(ContentType.JSON)
	      .accept(ContentType.JSON)
	      .pathParam("username", userName)
	      .body(payload)
	      .when()
	       .put(Nac_Routes.updateUrl);
	     return response;
	}
	public static Response deleteUser(String userName) {
		
		Response response = given()
		  .pathParam("username", userName)
		  .when()
		  .delete(Nac_Routes.deleteUrl);
		return response;
		
	}
	public static Response createUsers(List<User> payload) {
	      Response response=given()
	      .contentType(ContentType.JSON)
	      .accept(ContentType.JSON)
	      .body(payload)
	      .when()
	       .post(Nac_Routes.postUrlforListUser);
	     return response;
	}
public static Response loginUser(String userName,String password) {
		
		Response response = given()
		  .queryParam("username", userName)
		  .queryParam("password", password)
		  .when()
		  .get(Nac_Routes.getLogin);
		return response;
	
}
public static Response logOutUser()
{
	     Response response = given()
	      .log().all()
	      .when()
	       .get(Nac_Routes.getLogOut);
	     return response;
}
}
