package portfolio;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;
import static org.testng.Assert.*;
public class ShopTest {
 private WebDriver driver; private ShopPage shop;
 @BeforeMethod public void setup() throws Exception {driver=DriverFactory.create();shop=new ShopPage(driver);shop.open(getClass().getResource("/shop.html").toURI().toString());}
 @AfterMethod(alwaysRun=true) public void teardown(){if(driver!=null)driver.quit();}
 @Test(groups="smoke") public void validLogin(){shop.login("demo","demo-pass");assertTrue(shop.catalogVisible());}
 @DataProvider public Object[][] invalidCredentials(){return new Object[][]{{"demo","wrong"},{"unknown","demo-pass"},{"",""},{"demo",""},{"","demo-pass"}};}
 @Test(groups="regression",dataProvider="invalidCredentials") public void rejectedLogin(String user,String password){shop.login(user,password);assertEquals(shop.error(),"Invalid credentials");assertFalse(shop.catalogVisible());}
 @Test(groups="regression") public void cartQuantity(){shop.login("demo","demo-pass");shop.click("add");shop.click("add");assertEquals(shop.text("count"),"2");shop.click("remove");assertEquals(shop.text("count"),"1");}
}