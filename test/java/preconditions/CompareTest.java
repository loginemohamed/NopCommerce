package preconditions;

import Core.WebDriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.ComparePage;
import utils.CSVUtil;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CompareTest {
    private WebDriver driver;
    private ComparePage comparePage;

    @BeforeMethod
    @Parameters("browser")
    public void setup(@Optional("chrome") String browser) {
        driver = WebDriverFactory.createDriver(browser);
        driver.manage().window().maximize();
        driver.get("https://demo.nopcommerce.com/");
        comparePage = new ComparePage(driver);
    }

    @Test(dataProvider = "compareData")
    public void testAddProductsToCompare(String product1, String product2) {

        comparePage.searchProduct(product1);
        comparePage.addToCompare(product1);

        comparePage.searchProduct(product2);
        comparePage.addToCompare(product2);

        comparePage.openComparePage();

        Assert.assertTrue(comparePage.validateComparison(product1),
                " Product not found in comparison: " + product1);
        Assert.assertTrue(comparePage.validateComparison(product2),
                " Product not found in comparison: " + product2);
    }

    @DataProvider(name = "compareData")
    public Iterator<Object[]> getCompareData() {

        String filePath = "C:\\Users\\Logy Mohamed\\IdeaProjects\\NopCommerce\\src\\test\\java\\resources\\compareData.csv";

        List<String[]> data = CSVUtil.readCSV(filePath);
        List<Object[]> formatted = new ArrayList<>();

        for (String[] row : data) {
            if (row.length >= 2) {
                formatted.add(new Object[]{row[0].trim(), row[1].trim()});
            }
        }
        return formatted.iterator();
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
