package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage {

    WebDriver driver;

    WebElement dropdownMenu;
    Select option1;
    Select option2;

    public DropdownPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getDropdownMenu() {
        return driver.findElement(By.id("dropdown"));
    }

    public WebElement getOption1() {
        return driver.findElement(By.xpath("/html/body/div[2]/div/div/select/option[2]"));
    }

    public WebElement getOption2() {
        return driver.findElement(By.xpath("/html/body/div[2]/div/div/select/option[3]"));
    }

    //--------------------------------------------------

    public void clickOnDropdownMenu() {
        getDropdownMenu().click();
    }

    public void clickOnOption1() {
        getOption1().click();
    }

    public void clickOnOption2() {
        getOption2().click();
    }
}
