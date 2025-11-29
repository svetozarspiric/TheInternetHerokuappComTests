package Tests;

import Base.BaseTest;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CheckboxesTest extends BaseTest {

    @BeforeClass
    public void pageSetUp() {
        driver.navigate().to("https://the-internet.herokuapp.com/");
    }

    @Test
    public void userCanCheckBoxes() {
        homePage.clickOnCheckboxesText();

        checkboxesPage.clickOnCheckbox1();

        Assert.assertTrue(checkboxesPage.getCheckbox1().isSelected());
        Assert.assertTrue(checkboxesPage.getCheckbox2().isSelected());

        checkboxesPage.clickOnCheckbox1();
        checkboxesPage.clickOnCheckbox2();

        boolean checkBox1checked = false;
        boolean checkBox2checked = false;

        try {
            checkBox1checked = driver.findElement(By.cssSelector("input[type='checkbox']")).isSelected();
            checkBox2checked = driver.findElement(By.cssSelector("input[type='checkbox']")).isSelected();
        } catch (Exception e) {

        }
        Assert.assertFalse(checkBox1checked);
        Assert.assertFalse(checkBox2checked);
    }
}
