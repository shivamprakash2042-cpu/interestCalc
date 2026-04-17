package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import java.util.ArrayList;
import java.util.List;

public class HomeLoanPage {
    private WebDriver driver;
    
    private By mainHeaderMenu = By.xpath("//a[contains(text(),'Loan Calculators & Widgets')]");
    private By homeLoanSubMenu = By.linkText("Home Loan EMI Calculator");
    private By loanCalcSubMenu = By.linkText("Loan Calculator");
    private By tableRows = By.xpath("//tr[@class='row no-margin yearlypaymentdetails']");

    public HomeLoanPage(WebDriver driver) { this.driver = driver; }

    public void selectFromMenu(By subMenuLocator) {
        Actions actions = new Actions(driver);
        WebElement mainMenu = driver.findElement(mainHeaderMenu);
        actions.moveToElement(mainMenu).perform();
        actions.click(mainMenu).perform(); 
        driver.findElement(subMenuLocator).click();
    }

    public void navigateToHomeLoan() { selectFromMenu(homeLoanSubMenu); }
    public void navigateToLoanCalculator() { selectFromMenu(loanCalcSubMenu); }

    public List<List<String>> getYearlyTableData() {
        List<WebElement> rows = driver.findElements(tableRows);
        List<List<String>> tableData = new ArrayList<>();
        
        for (WebElement row : rows) {
            List<WebElement> cells = row.findElements(By.xpath("./th | ./td"));
            List<String> rowData = new ArrayList<>();
            for (WebElement cell : cells) {
                rowData.add(cell.getText().replace("\n", " ").trim());
            }
            tableData.add(rowData);
        }
        return tableData;
    }
}