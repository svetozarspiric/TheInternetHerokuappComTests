package Tests;

import Base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DropdownTest extends BaseTest {

    @BeforeClass
    public void pageSetUp() {
        driver.navigate().to("https://the-internet.herokuapp.com/");
    }

    @Test
    public void userCanSelectFromDropdownMenu() {
        homePage.clickOnDropdownText();
        dropdownPage.clickOnDropdownMenu();
        dropdownPage.clickOnOption1();
        dropdownPage.clickOnOption2();


        Assert.assertEquals(dropdownPage.getOption1().getText(), "Option 1");
        Assert.assertEquals(dropdownPage.getOption2().getText(), "Option 2");
        //sto se tice ovog testa, vido sam da ima "select", ali posto sam svakako kasnio
        //nisam hteo da eksperimentisem. Probacu za danasnji domaci.

    }
}
