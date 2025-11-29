package Base;

import Pages.AddRemoveElementsPage;
import Pages.CheckboxesPage;
import Pages.DropdownPage;
import Pages.HomePage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    public WebDriver driver;

    public HomePage homePage;
    public AddRemoveElementsPage addRemoveElementsPage;
    public CheckboxesPage checkboxesPage;
    public DropdownPage dropdownPage;

    @BeforeClass
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        homePage = new HomePage(driver);
        addRemoveElementsPage = new AddRemoveElementsPage(driver);
        checkboxesPage = new CheckboxesPage(driver);
        dropdownPage = new DropdownPage(driver);
    }
}
