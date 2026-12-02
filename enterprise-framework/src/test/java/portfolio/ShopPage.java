package portfolio;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.*;
import java.time.Duration;
public final class ShopPage {
 private final WebDriver driver;private final WebDriverWait wait;
 public ShopPage(WebDriver driver){this.driver=driver;wait=new WebDriverWait(driver,Duration.ofSeconds(10));}
 public void open(String url){driver.get(url);}
 public void login(String user,String password){wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user"))).sendKeys(user);driver.findElement(By.id("password")).sendKeys(password);wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#login button"))).click();}
 public boolean catalogVisible(){return driver.findElement(By.id("catalog")).isDisplayed();}
 public String error(){return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("error"))).getText();}
 public void click(String id){wait.until(ExpectedConditions.elementToBeClickable(By.id(id))).click();}
 public String text(String id){return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id))).getText();}
 public void clearCredentials(){driver.findElement(By.id("user")).clear();driver.findElement(By.id("password")).clear();}
}