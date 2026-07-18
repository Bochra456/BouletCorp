package classes.page_objects;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebElement;
import java.time.Duration;

import classes.utils.ConfigFileReader;
import classes.utils.Setup;

public class BouletCorpPage {

	    private WebDriverWait wait;
	    private ConfigFileReader configFileReader;


   public BouletCorpPage() {

	      
	        this.wait = new WebDriverWait(Setup.getDriver(),Duration.ofSeconds(10));

	        this.configFileReader = new ConfigFileReader();

	        PageFactory.initElements(Setup.getDriver(), this);
	    }

	
	/**@FindBy***/
	@FindBy(xpath = "//a[@href='/about']")
	public WebElement btnApropos;
	@FindBy(css = "img[src='/buttons/twitch.png']")
	public WebElement twitchWidget;
	@FindBy(css = "img[src='/buttons/masto.png']")
	public WebElement mastodonWidget;
	@FindBy(css = "img[src='/buttons/insta.png']")
	public WebElement instagram1Widget;
	@FindBy(css = "img[src='/buttons/insta_sec.png']")
	public WebElement instagram2Widget;
	@FindBy(css = "img[src='/buttons/artstation.png']")
	public WebElement artstationWidget;
	@FindBy(css = "img[src='/buttons/spotify.png']")
	public WebElement lesnouillesrampantesWidget;
	
	 public void goToUrl() {

	        Setup.getDriver().get(
	            configFileReader.getProperties("home.url"));
	    }



	    public void clickApropos() {

	        wait.until(ExpectedConditions.elementToBeClickable(btnApropos));

	        btnApropos.click();

	        wait.until(ExpectedConditions.urlContains("/about"));
	    }

	}