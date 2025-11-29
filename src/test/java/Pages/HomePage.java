package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    WebDriver driver;

    WebElement addRemoveElementsText;
    WebElement checkboxesText;
    WebElement dropdownText;

    //ovde mi je palo na pamet da moze i lista,
    // ali kasnim tako da u domacem za cetvrtak.

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getAddRemoveElementsText() {
        return driver.findElement(By.cssSelector("a[href='/add_remove_elements/']"));
    }

    public WebElement getCheckboxesText() {
        return driver.findElement(By.cssSelector("a[href='/checkboxes']"));
    }

    public WebElement getDropdownText() {
        return driver.findElement(By.cssSelector("a[href='/dropdown']"));
    }

    //---------------------------------------------

    public void clickOnAddRemoveText() {
        getAddRemoveElementsText().click();
    }

    public void clickOnCheckboxesText() {
        getCheckboxesText().click();
    }

    public void clickOnDropdownText() {
        getDropdownText().click();
    }
}
