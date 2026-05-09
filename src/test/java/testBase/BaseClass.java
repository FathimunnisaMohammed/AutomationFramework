package testBase;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

public class BaseClass {
  
	public WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@BeforeClass
	@Parameters({"browser", "os"})
	public void setUp(@Optional("chrome")String br, @Optional("windows")String os) throws IOException {
		logger = LogManager.getLogger(this.getClass());
		switch(br) {
		case "chrome": driver = new ChromeDriver(); break;
		case "edge": driver = new EdgeDriver(); break;
		case "firefox": driver = new FirefoxDriver(); break;
		default : System.out.println("Invalid browser");
		}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		FileInputStream f = new FileInputStream(System.getProperty("user.dir") + "./src/test/resources/config.properties");
		p = new Properties();
		p.load(f);
		
		driver.get(p.getProperty("app.url"));
		driver.manage().window().maximize();
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();
	}
}
