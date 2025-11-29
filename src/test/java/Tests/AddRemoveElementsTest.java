package Tests;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class AddRemoveElementsTest extends BaseTest {

    @BeforeClass
    public void pageSetUp() {
        driver.navigate().to("https://the-internet.herokuapp.com/");
    }

    @Test
    public void userCanAddRemoveElements() {
        homePage.clickOnAddRemoveText();
        addRemoveElementsPage.clickOnAddElementButton();

        WebElement deleteButton = driver.findElement(By.className("added-manually"));
        Assert.assertTrue(deleteButton.isDisplayed());

        deleteButton.click();

        boolean isDeleteButtonVisible = false;

        try {
            isDeleteButtonVisible = driver.findElement(By.className("added-manually")).isDisplayed();
        } catch (Exception e) {

        }
            Assert.assertFalse(isDeleteButtonVisible);

    }

}
