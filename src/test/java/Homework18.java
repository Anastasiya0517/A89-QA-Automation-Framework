import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Homework18 extends BaseTest{
 @Test
 public void playSong() throws InterruptedException {
     navigateToPage();
     provideEmail();
     providePassword();
     clickLogIn();
     Thread.sleep(2000);
     clickPlayNextSong();
     clickPlayButton();
     Assert.assertTrue(isSongPlaying());
 }




      public void clickPlayNextSong(){
         WebElement playNextSongButton=driver.findElement(By.cssSelector("[title='Play next song']"));
         playNextSongButton.click();
     }
      public void  clickPlayButton(){
         WebElement playButton= driver.findElement(By.cssSelector("[title='Play or resume']"));
         playButton.click();
     }

     public boolean isSongPlaying(){
     WebElement soundBar=driver.findElement(By.cssSelector("[alt='Sound bars']"));
     return soundBar.isDisplayed();
     }


 }

