package portfolio;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.*;
public final class DriverFactory {
 private DriverFactory(){}
 public static WebDriver create(){ ChromeOptions options=new ChromeOptions(); if(Boolean.parseBoolean(System.getProperty("headless","true"))) options.addArguments("--headless=new"); return new ChromeDriver(options); }
}