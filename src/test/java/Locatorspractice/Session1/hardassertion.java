package Locatorspractice.Session1;

import org.testng.Assert;
import org.testng.annotations.Test;

public class hardassertion {
	@Test
    public void sameValue() {
		
        int actual = 5;
        int expected = 5;
      // Assert.assertEquals(actual, expected, "Values are  equal!");
        Assert.assertNotEquals(actual, expected, "Values should not be equal!");
    }

}
