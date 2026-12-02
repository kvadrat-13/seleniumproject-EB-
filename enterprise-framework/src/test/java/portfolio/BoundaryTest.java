package portfolio;
import org.testng.annotations.Test;
import org.openqa.selenium.WebDriver;
import static org.testng.Assert.*;
public class BoundaryTest {
 @Test(groups="regression") public void invalidBrowserRejected(){expectThrows(IllegalArgumentException.class,()->DriverFactory.create("unsupported"));}
 @Test(groups="regression") public void emptyCartCannotCheckout() throws Exception{WebDriver d=DriverFactory.create();try{ShopPage p=new ShopPage(d);p.open(Fixture.url());p.login("demo","demo-pass");p.click("remove");assertEquals(p.text("count"),"0");p.click("checkout");assertEquals(p.text("receipt"),"Cart is empty");}finally{d.quit();}}
}