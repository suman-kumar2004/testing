import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class TestNGtest {

    @BeforeTest
    public void runbeforetest()
    {
        System.out.println("executing before every single test");
    }
    @Test
    public void testLogin()
    {
        System.out.println("testing the login");
    }
    @Test
    public  void testCreateUser()
    {
        System.out.println("testing the create user op-eration");
    }
}
