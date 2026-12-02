package portfolio;
import org.openqa.selenium.*;
public final class ShopPage {
 private final WebDriver driver;
 public ShopPage(WebDriver driver){this.driver=driver;}
 public void open(String url){driver.get(url);}
 public void login(String user,String password){driver.findElement(By.id("user")).sendKeys(user);driver.findElement(By.id("password")).sendKeys(password);driver.findElement(By.cssSelector("#login button")).click();}
 public boolean catalogVisible(){return driver.findElement(By.id("catalog")).isDisplayed();}
 public String error(){return driver.findElement(By.id("error")).getText();}
 public void click(String id){driver.findElement(By.id(id)).click();}
 public String text(String id){return driver.findElement(By.id(id)).getText();}
}