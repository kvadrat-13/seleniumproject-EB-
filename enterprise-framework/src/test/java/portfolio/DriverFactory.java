package portfolio;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;
public final class DriverFactory {
 private DriverFactory(){}
 public static WebDriver create(){
 boolean headless=Boolean.parseBoolean(System.getProperty("headless","true"));
 switch(System.getProperty("browser","chrome").toLowerCase(java.util.Locale.ROOT)){
 case "chrome": ChromeOptions c=new ChromeOptions();if(headless)c.addArguments("--headless=new");return new ChromeDriver(c);
 case "firefox": FirefoxOptions f=new FirefoxOptions();if(headless)f.addArguments("-headless");return new FirefoxDriver(f);
 default:throw new IllegalArgumentException("Unsupported browser");
 }}
}