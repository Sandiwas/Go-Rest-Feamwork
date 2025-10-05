package api.payload;

import com.github.javafaker.Faker;

public class User {

	String name;
	String email;
	String gender;
	String status;
	Faker faker;
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}
	
    public User generatePayload(String name, String gender, String status) {
    	faker=new Faker();
        User userPlayload = new User();
        userPlayload.setName(name);
        userPlayload.setGender(gender);
        userPlayload.setEmail(faker.internet().safeEmailAddress());
        userPlayload.setStatus(status);
        return userPlayload;
    }
    
    public User updatedPayload() {
    	faker=new Faker();
        User userPlayload = new User();
        userPlayload.setName(faker.name().fullName());
        userPlayload.setGender(faker.options().option("male", "female"));
        userPlayload.setEmail(faker.internet().safeEmailAddress());
        userPlayload.setStatus(faker.options().option("active", "inactive"));
        return userPlayload;
    }

}
