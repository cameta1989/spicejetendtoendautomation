package Locatorspractice.Session1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class parametertesting {
	//you have to print name ,hometown and birth month of five of your friends
	 @DataProvider(name = "friendData")
	    public Object[][] friendData() {
	        Object[][] data = new Object[5][3];

	        data[0][0] = "Chanchareek";
	        data[0][1] = "India";
	        data[0][2] = "March";

	        data[1][0] = "Rudresh";
	        data[1][1] = "Udaipur";
	        data[1][2] = "April";

	        data[2][0] = "Sachin";
	        data[2][1] = "Mumbai";
	        data[2][2] = "May";

	        data[3][0] = "Hardik";
	        data[3][1] = "Ahmedabad";
	        data[3][2] = "June";

	        data[4][0] = "Steve";
	        data[4][1] = "Sydney";
	        data[4][2] = "December";

	        return data;
	    }

	    @Test(dataProvider = "friendData")
	    public void printFriendDetails(String name, String hometown, String birthMonth) {
	        System.out.println("Name: " + name + ", Hometown: " + hometown + ", Birth Month: " + birthMonth);
	    }
	} 

	 
			 
	


