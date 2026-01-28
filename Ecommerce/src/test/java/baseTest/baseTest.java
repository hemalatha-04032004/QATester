package baseTest;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeMethod;

import com.ecommerce.browserFactory.BrowserManager;
import com.ecommerce.pageObjects.AuthenticationPage;
import com.ecommerce.utils.AcessPropertyFiles;

public class baseTest {
	private WebDriver driver;
	protected AuthenticationPage ap;
	private AcessPropertyFiles propFile;
	
	@BeforeMethod
	public void preCondition() throws IOException {
		BrowserManager manager = new BrowserManager();
		driver = manager.browserInit("CHROME");
		driver.manage().window().maximize();
		propFile = new AcessPropertyFiles();
		String wait = propFile.prop.getProperty("minwait");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Integer.parseInt(wait)));
		driver.manage().deleteAllCookies();
		String url = propFile.prop.getProperty("testurl");
		driver.get(url);
		ap=new AuthenticationPage(driver);		
	
	}

}
