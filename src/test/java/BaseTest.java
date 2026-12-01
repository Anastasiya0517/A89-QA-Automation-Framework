import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {
public WebDriver driver=null;
public String url;


    @BeforeSuite
    static void setupClass() {
        WebDriverManager.chromedriver().setup();
    }
    @BeforeMethod
    @Parameters({"BaseUrl"})
    public void launchBrowser(String BaseURL){
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        driver=new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        url=BaseURL;
        navigateToPage();
    }


    public void navigateToPage(){
        driver.get(url);
}

    public void provideEmail(){
        WebElement emailField = driver.findElement(By.cssSelector("[type='email']"));
        emailField.clear();
        emailField.sendKeys("anastasiya.hutsalyuk@testpro.io");
}
    public void providePassword(){
        WebElement emailField = driver.findElement(By.cssSelector("[type='password']"));
        emailField.clear();
        emailField.sendKeys("D5wS5XP1");
    }
    public void clickLogIn(){
        WebElement logInButton=driver.findElement(By.cssSelector("[type='submit']"));
        logInButton.click();
    }
    public void searchSong(String name) throws InterruptedException {
        WebElement searchField=driver.findElement(By.cssSelector("[type='search']"));
        searchField.clear();
        searchField.sendKeys(name);
        Thread.sleep(2000);
    }
    public void clickViewAll() throws InterruptedException {
        WebElement viewAllButton=driver.findElement(By.cssSelector("[data-test='view-all-songs-btn']"));
        viewAllButton.click();
        Thread.sleep(2000);
    }
    public void clickFirstSong() throws InterruptedException {
        WebElement firstSong= driver.findElement(By.xpath("//section[@id='songResultsWrapper'] //tr[@class='song-item'][1]"));
        firstSong.click();
        Thread.sleep(2000);
    }
    public void clickAddTo() throws InterruptedException {
        WebElement addToButton= driver.findElement(By.cssSelector("[title='Add selected songs to…']"));
        addToButton.click();
        Thread.sleep(2000);
    }
    public void choosePlayList() throws InterruptedException {
        WebElement playlistName=driver.findElement(By.xpath("//section[@id='songResultsWrapper']//li[contains(text(), 'Homework-17')] "));
        playlistName.click();
        Thread.sleep(2000);
    }
public String getAddToPlaylistSuccessMsg(){
        WebElement notification=driver.findElement(By.cssSelector("div.success.show"));
        return notification.getText();
}
    public void findPlayList() {
        WebElement clickPlayList = driver.findElement(By.xpath("//section[@id='playlists']//a[contains(text(), 'Homework-19')]"));
        clickPlayList.click();
    }
    public void clickDeleteButton() {
        WebElement deleteButton = driver.findElement((By.cssSelector("[title='Delete this playlist']")));
        deleteButton.click();
    }
    public String getDeletedPlaylistMessage(){
        WebElement notification = driver.findElement(By.cssSelector("div.success.show"));
        return notification.getText();
    }

    @AfterMethod
    public void closeBrowser(){
        driver.quit();
    }


}