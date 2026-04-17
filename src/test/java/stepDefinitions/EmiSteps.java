package stepDefinitions;

import factory.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.JavascriptExecutor;
import pages.CarLoanPage;
import pages.HomeLoanPage;
import pages.LoanCalcPage;
import utils.ExcelUtils;
import java.util.List;

public class EmiSteps {

    CarLoanPage carLoanPage = new CarLoanPage(DriverFactory.getDriver());
    HomeLoanPage homeLoanPage = new HomeLoanPage(DriverFactory.getDriver());
    LoanCalcPage loanCalcPage = new LoanCalcPage(DriverFactory.getDriver());

    @Given("user is on the EMI Calculator website")
    public void user_is_on_the_website() {
        DriverFactory.getDriver().get("https://emicalculator.net/");
    }

    // --- Task 1: Car Loan ---
    @When("user navigates to the Car Loan tab")
    public void user_navigates_car_loan() {
        carLoanPage.navigateToCarLoan();
    }

    @When("processes car loan data from Excel row {int}")
    public void processes_car_loan(Integer rowIndex) throws Exception {
        String amount = ExcelUtils.getCellData("CarLoan", rowIndex, 0);
        String interest = ExcelUtils.getCellData("CarLoan", rowIndex, 1);
        String tenure = ExcelUtils.getCellData("CarLoan", rowIndex, 2);
        carLoanPage.setLoanDetails(amount, interest, tenure);
    }

    @Then("user extracts first month details and writes back to excel row {int}")
    public void extract_and_write_back(Integer rowIndex) {
        try {
            // Removed the manual Javascript scroll from here, it's now handled smoothly in the Page class
            carLoanPage.expandFirstYear(); 
            String[] details = carLoanPage.getFirstMonthDetails();
            
            // Print to console to prove it's capturing data
            System.out.println("Row " + rowIndex + " Captured -> Principal: " + details[0] + " | Interest: " + details[1]);
            
            // Write to Excel
            ExcelUtils.writeResult("CarLoan", rowIndex, 3, details[0]); 
            ExcelUtils.writeResult("CarLoan", rowIndex, 4, details[1]);
            
        } catch (Exception e) {
            System.out.println("Failed to write to row " + rowIndex + ": " + e.getMessage());
            ExcelUtils.writeResult("CarLoan", rowIndex, 3, "ERROR");
            ExcelUtils.writeResult("CarLoan", rowIndex, 4, "ERROR");
        }
    }

    // --- Task 2: Home Loan Table ---
    @When("user navigates to {string} via the main menu")
    public void navigate_via_menu(String menu) {
        if(menu.equals("Home Loan")) homeLoanPage.navigateToHomeLoan();
        else if (menu.equals("Loan Calculator")) homeLoanPage.navigateToLoanCalculator();
    }

    @Then("user extracts the year on year table data and stores in excel")
    public void extract_table() {
        ((JavascriptExecutor) DriverFactory.getDriver()).executeScript("window.scrollBy(0,1200)");
        List<List<String>> yearlyData = homeLoanPage.getYearlyTableData();
        int rowCounter = 1;
        for (List<String> row : yearlyData) {
            ExcelUtils.writeRowData("HomeLoanData", rowCounter, row);
            rowCounter++;
        }
    }

    // --- Task 3: Loan Calculator UI ---
    @When("user switches to the {string} tab")
    public void switch_tab(String tab) {
        loanCalcPage.switchCalculatorTab(tab);
    }

    @When("user tests the inputs reading from Excel sheet {string} row {int}")
    public void test_inputs(String sheet, Integer row) throws Exception {
        String amt = ExcelUtils.getCellData(sheet, row, 0);
        String r = ExcelUtils.getCellData(sheet, row, 1);
        String t = ExcelUtils.getCellData(sheet, row, 2);
        String f = ExcelUtils.getCellData(sheet, row, 3);
        loanCalcPage.enterLoanDetails(amt, r, t, f);
    }

    @Then("user validates slider movements and scale changes")
    public void validate_ui() {
        loanCalcPage.moveSliderAndValidate(50);
        loanCalcPage.validateTenureScaleChange();
    }

    @When("user selects EMI Scheme as {string} and starts from {string} {string}")
    public void select_scheme_and_calendar(String scheme, String month, String year) {
        ((JavascriptExecutor) DriverFactory.getDriver()).executeScript("window.scrollBy(0,400)");
        loanCalcPage.selectEmiScheme(scheme);
        loanCalcPage.selectStartingDate(month, year);
    }
}