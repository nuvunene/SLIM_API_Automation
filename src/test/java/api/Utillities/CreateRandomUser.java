package api.Utillities;

import java.util.ArrayList;
import java.util.List;

import com.github.javafaker.Faker;

import api.PayLoad.User;

public class CreateRandomUser {

	public static User createRandomUser()
	{
		Faker faker=new Faker();
  	   User userPayload=new User();
  	userPayload.setId(faker.idNumber().hashCode());
  	userPayload.setUsername(faker.name().username());
  	userPayload.setFirstName(faker.name().firstName());
  	userPayload.setLastName(faker.name().lastName());
  	userPayload.setEmail(faker.internet().safeEmailAddress());
  	userPayload.setPassword(faker.internet().password(5, 10));
  	userPayload.setPhone(faker.phoneNumber().cellPhone());
  	return userPayload;
  	
	}
	public static List<User> createRandomUsers(int n)
	{
		List<User>users=new ArrayList<User>();
		for(int i=1;i<=n;i++)
		{
			users.add(createRandomUser());
		}
		return users;
	}
}
