package api.test;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoint.UserEndPoints;
import api.payloads.User;
import io.restassured.response.Response;
import junit.framework.Assert;

public class UserTest {

	Faker faker;
	User userPayload;
	
	@BeforeClass
	public void setupData() {
		
		faker=new Faker();
		userPayload=new User();
		
		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setUsername(faker.name().username());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		
		
	}
	
	@Test(priority=1)
	public void testPost() {
		
		Response response=UserEndPoints.CreateUser(userPayload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=2)
	public void testGetUser() {
		Response response=UserEndPoints.getUser(this.userPayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
	@Test(priority=3)
	public void testUpdateUser() {
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().emailAddress());
		Response response=UserEndPoints.UpdateUser(this.userPayload.getUsername(), userPayload);
		response.then().log().all().statusCode(200);
		
		Response afterupdate=UserEndPoints.getUser(this.userPayload.getUsername());
		afterupdate.then().log().all().statusCode(200);
		
	}
	
	@Test(priority=4)
	public void testDeleteUser() {
		Response response=UserEndPoints.deleteUser(this.userPayload.getUsername());
		response.then().log().all().statusCode(200);
		
		Response afterDelete=UserEndPoints.getUser(this.userPayload.getUsername());
		afterDelete.then().log().all().statusCode(404);
	}
}
