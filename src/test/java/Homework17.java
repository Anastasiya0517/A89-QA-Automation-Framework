import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework17 extends BaseTest {

    @Test
    public void  addSongToPlaylist() throws InterruptedException{

       String expectedSongAddedMessage="Added 1 song into \"homework-17.\"";


         navigateToLogInPage();
         provideEmail("anastasiya.hutsalyuk@testpro.io");
         providePassword("D5wS5XP1");
         clickLogIn();
         Thread.sleep(2000);
        searchField("dark");
        viewAllButton();
        selectFirstSong();
        addToButton();
        chooseThePlaylist();
        Assert.assertEquals(getAddToPlaylistSuccessMsg(), expectedSongAddedMessage);






    }
}
