package portfolio;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
public class BrowserTest {
 @Test(groups="smoke") public void opensFixture() throws Exception {
  WebDriver driver=DriverFactory.create();
  try {new ShopPage(driver).open(getClass().getResource("/shop.html").toURI().toString());assertEquals(driver.getTitle(),"Portfolio Shop");}finally{driver.quit();}
 }
}