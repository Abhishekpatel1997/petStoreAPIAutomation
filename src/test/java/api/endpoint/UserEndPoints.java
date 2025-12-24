package api.endpoint;
import java.util.HashMap;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.json.JSONArray;
import org.json.JSONObject;
import org.testng.annotations.Test;

import api.payloads.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import junit.framework.Assert;


public class UserEndPoints {

	 public static Response CreateUser(User payload){
		 
		 Response response=given()
		 .contentType(ContentType.JSON)
		 .accept(ContentType.JSON)
		 .body(payload)
		 .when()
		 .post(Routes.post_Url);
		 
		 return response;
	 }
	 

	 public static Response getUser(String userName){
		 
		 Response response=given()
		 .pathParam("username", userName)
		 .when()
		 .get(Routes.get_Url);
		 
		 return response;
	 }
	 

	 public static Response UpdateUser(String userName, User payloads){
		 
		 Response response=given()
		 .contentType(ContentType.JSON)
		 .accept(ContentType.JSON)
		 .pathParam("username", userName)
		 .body(payloads)
		 .when()
		 .put(Routes.put_Url);
		 
		 return response;
	 }
	 
 public static Response deleteUser(String userName){
		 
		 Response response=given()
		 .pathParam("username", userName)
		 .when()
		 .delete(Routes.delete_Url);
		 
		 return response;
	 }


}
