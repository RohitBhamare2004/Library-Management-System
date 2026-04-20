package model;

//User class represents a library user

public class User {
	
	private int userId;   // Unique user ID
    private String userName;  // User name
    
    //getter and setter 
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	
	//toString 
	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + "]";
	}
	
	//param constructor 
	public User(int userId, String userName) {
		super();
		this.userId = userId;
		this.userName = userName;
	}


    
}
