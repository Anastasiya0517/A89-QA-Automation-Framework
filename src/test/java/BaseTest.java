import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import java.time.Duration;

public class BaseTest {

    public WebDriver driver =null;
    public String url="https://qa.koel.app/";

    @BeforeSuite
    static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
public void LaunchBrowser(){
    ChromeOptions options = new ChromeOptions();
    options.addArguments("--remote-allow-origins=*");

    driver= new ChromeDriver(options);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.manage().window().maximize();
}



public void navigateToLogInPage() {
        driver.get(url);
    }

    public void provideEmail(String email) {
        WebElement emailField = driver.findElement(By.cssSelector("[type='email']"));
        emailField.clear();
        emailField.sendKeys(email);
}

    public void providePassword(String password) {
        WebElement passwordField = driver.findElement(By.cssSelector("[type='password']"));
        passwordField.clear();
        passwordField.sendKeys(password);
}

    public void clickLogIn() {
        WebElement logInButton = driver.findElement(By.cssSelector("[type='submit']"));
        logInButton.click();
    }
    public void searchField(String name) {
        WebElement searchField = driver.findElement(By.cssSelector("[type='search']"));
        searchField.clear();
        searchField.sendKeys(name);
    }
    public void viewAllButton() {
        WebElement viewAllButton = driver.findElement(By.xpath("//button[@data-test='view-all-songs-btn']"));
        viewAllButton.click();
    }
    public void selectFirstSong() {
        WebElement selectFirstSong = driver.findElement(By.xpath("//section[@id='songResultsWrapper']//tr[@class='song-item'][1]"));
        selectFirstSong.click();
    }
    public void addToButton() {
        WebElement addToButton = driver.findElement(By.xpath("//section[@id='songResultsWrapper']//button[@title='Add selected songs to…']"));
        addToButton.click();

}
    public void chooseThePlaylist() {
        WebElement chooseThePlaylist = driver.findElement(By.xpath("//section[@id='songResultsWrapper']//li[contains(text(), 'homework-17')]"));
        chooseThePlaylist.click();

}


     public String getAddToPlaylistSuccessMsg() {
        WebElement notification = driver.findElement(By.cssSelector("div.success.show"));
        return notification.getText();
}


    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }
}