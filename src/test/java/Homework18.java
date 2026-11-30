import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework18 extends BaseTest {
    @Test

    public void  playSong() throws InterruptedException  {
        navigateToLogInPage();
        provideEmail("anastasiya.hutsalyuk@testpro.io");
        providePassword("D5wS5XP1");
        clickLogIn();
        Thread.sleep(2000);
        playNextSongButton();
        playSongButton();
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='sound-bar-play']")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("[data-testid='pause-btn']")).isDisplayed());



    }
}
