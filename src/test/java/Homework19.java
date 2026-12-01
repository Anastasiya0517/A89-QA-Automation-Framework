import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework19 extends BaseTest{
    @Test
    public void deletePlaylist() throws InterruptedException {
        String expectedPlaylistDeletedMessage="Deleted playlist \"Homework-19.\"";
        provideEmail();
        providePassword();
        clickLogIn();
        Thread.sleep(2000);
        findPlayList();
        clickDeleteButton();
        Assert.assertEquals(getDeletedPlaylistMessage(), expectedPlaylistDeletedMessage);
    }


    }

