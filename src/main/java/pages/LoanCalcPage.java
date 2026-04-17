package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class LoanCalcPage {
    private WebDriver driver;

    private By emiCalcTab = By.id("emi-calc");
    private By loanAmountCalcTab = By.id("loan-amount-calc");
    private By loanAmountInput = By.id("loanamount");
    private By interestInput = By.id("loaninterest");
    private By tenureInput = By.id("loanterm");
    private By feesInput = By.id("loanfees");
    private By feesSlider = By.cssSelector("#loanfeesslider .ui-slider-handle");
    private By yearToggle = By.xpath("//label[text()='Yr ']");
    private By monthToggle = By.xpath("//label[text()='Mo ']");
    private By tenureSliderTrack = By.id("loantermslider"); 
    private By emiInAdvance = By.xpath("//label[text()='EMI in Advance']");
    private By emiInArrears = By.xpath("//label[text()='EMI in Arrears']");
    private By calendarInput = By.id("startmonthyear");
    private By datePickerMonths = By.cssSelector(".datepicker-months .month");
    private By datePickerYearSwitch = By.cssSelector(".datepicker-months .datepicker-switch");
    private By datePickerYears = By.cssSelector(".datepicker-years .year");

    public LoanCalcPage(WebDriver driver) { this.driver = driver; }

    public void switchCalculatorTab(String tabName) {
        if (tabName.equalsIgnoreCase("EMI Calculator")) driver.findElement(emiCalcTab).click();
        else if (tabName.equalsIgnoreCase("Loan Amount Calculator")) driver.findElement(loanAmountCalcTab).click();
    }

    public void enterLoanDetails(String amount, String interest, String tenure, String fees) {
        driver.findElement(loanAmountInput).clear(); driver.findElement(loanAmountInput).sendKeys(amount, Keys.TAB);
        driver.findElement(interestInput).clear(); driver.findElement(interestInput).sendKeys(interest, Keys.TAB);
        driver.findElement(tenureInput).clear(); driver.findElement(tenureInput).sendKeys(tenure, Keys.TAB);
        if (fees != null && !fees.isEmpty()) {
            driver.findElement(feesInput).clear(); driver.findElement(feesInput).sendKeys(fees, Keys.TAB);
        }
    }

    public void moveSliderAndValidate(int xOffset) {
        WebElement slider = driver.findElement(feesSlider);
        String initialValue = driver.findElement(feesInput).getAttribute("value");
        new Actions(driver).dragAndDropBy(slider, xOffset, 0).perform();
        Assert.assertNotEquals(initialValue, driver.findElement(feesInput).getAttribute("value"));
    }

    public void validateTenureScaleChange() {
        driver.findElement(monthToggle).click();
        try { Thread.sleep(500); } catch (InterruptedException e) {}
        Assert.assertTrue(driver.findElement(tenureSliderTrack).isDisplayed());
        driver.findElement(yearToggle).click(); 
    }

    public void selectEmiScheme(String scheme) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // This XPath is much more robust as it looks for the text regardless of spacing
        String xpath = "//label[contains(normalize-space(), '" + scheme + "')]";
        WebElement schemeElement = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
        
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", schemeElement);
        
        try {
            schemeElement.click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", schemeElement);
        }
    }  
    

    public void selectStartingDate(String monthShort, String year) {
        driver.findElement(calendarInput).click();
        driver.findElement(datePickerYearSwitch).click();
        for (WebElement yr : driver.findElements(datePickerYears)) {
            if (yr.getText().equals(year)) { yr.click(); break; }
        }
        for (WebElement mo : driver.findElements(datePickerMonths)) {
            if (mo.getText().equals(monthShort)) { mo.click(); break; }
        }
    }
}