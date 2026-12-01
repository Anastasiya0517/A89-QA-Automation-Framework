import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework17 extends BaseTest {
    @Test
    public void addSongToPlaylist() throws InterruptedException {
        navigateToPage();
        provideEmail();
        providePassword();
        clickLogIn();
        Thread.sleep(2000);
        searchSong("dark");
        clickViewAll();
        clickFirstSong();
        clickAddTo();
        choosePlayList();
String expectedNotificationMsg="Added 1 song into \"Homework-17.\"";
        Assert.assertEquals(getAddToPlaylistSuccessMsg(), expectedNotificationMsg);
    }
}
