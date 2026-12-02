package portfolio;
import org.openqa.selenium.*;
import org.testng.ITestResult;
import org.testng.annotations.*;
import java.nio.file.*;
import java.util.UUID;
import java.util.logging.Logger;
import static org.testng.Assert.*;
public class ShopTest {
 private static final Logger LOG=Logger.getLogger(ShopTest.class.getName());
 private final ThreadLocal<WebDriver> drivers=new ThreadLocal<>();
 private final ThreadLocal<ShopPage> pages=new ThreadLocal<>();
 private ShopPage shop(){return pages.get();}
 @BeforeMethod(alwaysRun=true) public void setup() throws Exception {WebDriver d=DriverFactory.create();drivers.set(d);ShopPage p=new ShopPage(d);pages.set(p);p.open(Fixture.url());}
 @AfterMethod(alwaysRun=true) public void teardown(ITestResult result){WebDriver d=drivers.get();try{if(d!=null&&!result.isSuccess()){try{Path dir=Files.createDirectories(Path.of("target","screenshots"));Files.write(dir.resolve(result.getName()+"-"+UUID.randomUUID()+".png"),((TakesScreenshot)d).getScreenshotAs(OutputType.BYTES));}catch(Exception e){LOG.warning("Screenshot unavailable: "+e.getMessage());}}}finally{try{if(d!=null)d.quit();}finally{drivers.remove();pages.remove();}}}
 @Test(groups="smoke") public void validLogin(){shop().login("demo","demo-pass");assertTrue(shop().catalogVisible());}
 @DataProvider(parallel=true) public Object[][] invalidCredentials(){return new Object[][]{{"demo","wrong"},{"unknown","demo-pass"},{"",""},{"demo",""},{"","demo-pass"}};}
 @Test(groups="regression",dataProvider="invalidCredentials") public void rejectedLogin(String user,String password){shop().login(user,password);assertEquals(shop().error(),"Invalid credentials");assertFalse(shop().catalogVisible());}
 @Test(groups="regression") public void cartQuantity(){shop().login("demo","demo-pass");shop().click("add");shop().click("add");assertEquals(shop().text("count"),"2");shop().click("remove");assertEquals(shop().text("count"),"1");}
 @Test(groups="regression") public void checkoutAndLogout(){shop().login("demo","demo-pass");shop().click("add");shop().click("checkout");assertEquals(shop().text("receipt"),"Order confirmed");assertEquals(shop().text("count"),"0");shop().click("logout");assertFalse(shop().catalogVisible());}
 @Test(groups="regression") public void logoutClearsCartAndCredentials(){shop().login("demo","demo-pass");shop().click("add");shop().click("logout");shop().login("demo","demo-pass");assertEquals(shop().text("count"),"0");}
 @Test(groups="regression") public void repeatedCheckoutDoesNotReuseCart(){shop().login("demo","demo-pass");shop().click("add");shop().click("checkout");assertEquals(shop().text("receipt"),"Order confirmed");shop().click("checkout");assertEquals(shop().text("receipt"),"Cart is empty");}
 @Test(groups="regression") public void retryAfterRejectedLogin(){shop().login("demo","wrong");assertEquals(shop().error(),"Invalid credentials");shop().clearCredentials();shop().login("demo","demo-pass");assertTrue(shop().catalogVisible());}
}