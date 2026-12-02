package portfolio;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.*;
import org.openqa.selenium.firefox.*;
import org.openqa.selenium.remote.RemoteWebDriver;
import java.net.URI;
public final class DriverFactory {
 private DriverFactory(){}
 private static java.net.URL remoteUrl(String grid){try{return URI.create(grid).toURL();}catch(java.net.MalformedURLException e){throw new IllegalArgumentException("Invalid Grid URL",e);}}
 public static WebDriver create(){return create(System.getProperty("browser","chrome"));}
 public static WebDriver create(String browser){
 boolean headless=Boolean.parseBoolean(System.getProperty("headless","true"));String grid=System.getProperty("gridUrl","");
 switch(browser.toLowerCase(java.util.Locale.ROOT)){
 case "chrome": ChromeOptions c=new ChromeOptions();if(headless)c.addArguments("--headless=new");return grid.isBlank()?new ChromeDriver(c):new RemoteWebDriver(remoteUrl(grid),c);
 case "firefox": FirefoxOptions f=new FirefoxOptions();if(headless)f.addArguments("-headless");return grid.isBlank()?new FirefoxDriver(f):new RemoteWebDriver(remoteUrl(grid),f);
 default:throw new IllegalArgumentException("Unsupported browser: "+browser);
 }}
}