package api.test;

import org.testng.annotations.Test;

import api.endpoint.UserEndPoints;
import api.payloads.User;
import api.utilities.DataProviders;
import io.restassured.response.Response;
import junit.framework.Assert;

public class DataDrivenTest {

	@Test(priority=1, dataProvider="Data", dataProviderClass=DataProviders.class)
	public void testPost(String id, String username, String firstName, String lastName, String email, String password, String phone) {
		
		User userPayload=new User();
		userPayload.setId(Integer.parseInt(id));
		userPayload.setUsername(username);
		userPayload.setEmail(email);
		userPayload.setFirstName(firstName);
		userPayload.setLastName(lastName);
		userPayload.setPassword(password);
		userPayload.setPhone(phone);
		
		Response response=UserEndPoints.CreateUser(userPayload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
}
