package portfolio;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import static org.testng.Assert.*;
public class BoundaryTest {
 @Test(groups="regression") public void invalidBrowserRejected(){String old=System.getProperty("browser");try{System.setProperty("browser","unsupported");expectThrows(IllegalArgumentException.class,DriverFactory::create);}finally{if(old==null)System.clearProperty("browser");else System.setProperty("browser",old);}}
 @Test(groups="regression") public void emptyCartCannotCheckout() throws Exception{WebDriver d=DriverFactory.create();try{ShopPage p=new ShopPage(d);p.open(getClass().getResource("/shop.html").toURI().toString());p.login("demo","demo-pass");p.click("remove");assertEquals(p.text("count"),"0");p.click("checkout");assertEquals(p.text("receipt"),"Cart is empty");}finally{d.quit();}}
}