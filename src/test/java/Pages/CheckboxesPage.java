package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class CheckboxesPage {

    WebDriver driver;

    WebElement checkbox1;
    WebElement checkbox2;

    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
    }

    public WebElement getCheckbox1() {
        return driver.findElement(By.xpath("/html/body/div[2]/div/div/form/input[1]"));
    }

    public WebElement getCheckbox2() {
        return driver.findElement(By.xpath("/html/body/div[2]/div/div/form/input[2]"));
    }

    //---------------------------------------------------

    public void clickOnCheckbox1() {
        getCheckbox1().click();
    }

    public void clickOnCheckbox2() {
        getCheckbox2().click();
    }
}
