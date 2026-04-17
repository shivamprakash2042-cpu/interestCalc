package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class CarLoanPage {
    private WebDriver driver;

    private By carLoanTab = By.id("car-loan");
    private By loanAmountInput = By.id("loanamount");
    private By interestInput = By.id("loaninterest");
    private By tenureInput = By.id("loanterm");

    public CarLoanPage(WebDriver driver) { 
        this.driver = driver; 
    }

    public void navigateToCarLoan() {
        driver.findElement(carLoanTab).click();
    }

    public void setLoanDetails(String amount, String interest, String tenure) {
        // Using Ctrl+A and Backspace is much safer than .clear() for formatted number boxes
        WebElement amountBox = driver.findElement(loanAmountInput);
        amountBox.sendKeys(Keys.CONTROL, "a");
        amountBox.sendKeys(Keys.BACK_SPACE);
        amountBox.sendKeys(amount, Keys.TAB);
        
        WebElement intBox = driver.findElement(interestInput);
        intBox.sendKeys(Keys.CONTROL, "a");
        intBox.sendKeys(Keys.BACK_SPACE);
        intBox.sendKeys(interest, Keys.TAB);

        WebElement tenureBox = driver.findElement(tenureInput);
        tenureBox.sendKeys(Keys.CONTROL, "a");
        tenureBox.sendKeys(Keys.BACK_SPACE);
        tenureBox.sendKeys(tenure, Keys.TAB);
    }

    public void expandFirstYear() throws Exception {
        // 1. Give the site time to calculate the EMI and draw the table
        Thread.sleep(2500); 

        JavascriptExecutor js = (JavascriptExecutor) driver;

        // 2. Check if the table actually generated (This handles invalid data like 'ABCDE' gracefully)
        Long rowCount = (Long) js.executeScript("return document.querySelectorAll('.yearlypaymentdetails').length;");
        if (rowCount == 0) {
            throw new Exception("Table did not render - Likely invalid input data in Excel.");
        }

        // 3. Scroll to the table safely
        js.executeScript("document.getElementById('emipaymenttable').scrollIntoView({block: 'center'});");
        Thread.sleep(1000);

        // 4. THE BYPASS: Direct DOM click on the first year's cell. This ignores all ads/overlays.
        js.executeScript("document.querySelector('.yearlypaymentdetails td').click();");
        
        // 5. Wait for the months to slide down
        Thread.sleep(1000); 
    }

    public String[] getFirstMonthDetails() throws Exception {
        JavascriptExecutor js = (JavascriptExecutor) driver;

        // THE BYPASS: Direct DOM extraction of the text. No Selenium visibility waits needed.
        String principal = (String) js.executeScript("return document.querySelector('.monthlypaymentdetails td:nth-child(2)').innerText;");
        String interest = (String) js.executeScript("return document.querySelector('.monthlypaymentdetails td:nth-child(3)').innerText;");

        // Scroll back to the top for the next loop
        js.executeScript("window.scrollTo(0, 0);");

        return new String[]{principal, interest};
    }
}