package portfolio;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
public class BrowserTest {
 @Test(groups="smoke") public void opensFixture() throws Exception {
  ChromeDriver driver=new ChromeDriver(new ChromeOptions().addArguments("--headless=new"));
  try { driver.get(getClass().getResource("/shop.html").toURI().toString()); assertEquals(driver.getTitle(),"Portfolio Shop"); } finally {driver.quit();}
 }
}
