package Locatorspractice.Session1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class dataprovider {
	
	@DataProvider
	public Object[] [] getData() {
		Object[] [] data= new Object[3] [2];
		data [0] [0]="chanchareek username";
		data [0] [1]= "chanchareek password";
				
		data [1] [0]= "pragra username";
		data [1] [1]= "pragra password";
				
		data [2] [0]= "fb username";
	   data [2] [1]= "fb password";
	   return data;
				
		
		
		
	}
	@Test(dataProvider="getData")
	public void abc(String username, String Password)
	{
		System.out.println("login with"+username);
		System.out.println("enter this password :+Password");
	}

}
