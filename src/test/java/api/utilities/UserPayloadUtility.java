package api.utilities;

import com.github.javafaker.Faker;
import api.payload.User;

public class UserPayloadUtility {
	  static Faker faker = new Faker();
	  User generateuser;
	  User Updateuser;

	   
	    public static User generatePayload(String name, String gender, String status) {
	        User generateuser = new User();
	        generateuser.setName(name);
	        generateuser.setGender(gender);
	        generateuser.setStatus(status);
	        generateuser.setEmail(faker.internet().safeEmailAddress());
	        return generateuser;
	    }

	    public static User updatedPayload() {
	        User Updateuser = new User();
	        Updateuser.setName(faker.name().fullName());
	        Updateuser.setGender(faker.options().option("male", "female"));
	        Updateuser.setStatus(faker.options().option("active", "inactive"));
	        Updateuser.setEmail(faker.internet().safeEmailAddress());
	        return Updateuser;
	    }
	}

