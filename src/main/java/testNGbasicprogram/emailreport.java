package testNGbasicprogram;

import org.testng.Assert;
import org.testng.SkipException;
import org.testng.annotations.Test;

public class emailreport {
    @Test
    public  void passTest()
    {
        Assert.assertTrue(true);
        System.out.println("pass test");
    }
    @Test
    public  void failTest()
    {
        Assert.assertFalse(true);
        System.out.println("fail test");
    }
    @Test
    public void skipTest()
    {
        throw new SkipException("this method is skiped testing");
    }

}
