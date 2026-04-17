@hackathon
Feature: EMI Calculator End-to-End Validations

  Background:
    Given user is on the EMI Calculator website

  # TASK 1
  Scenario Outline: Car Loan Calculation and Write Back
    When user navigates to the Car Loan tab
    And processes car loan data from Excel row <Row>
    Then user extracts first month details and writes back to excel row <Row>

    Examples:
      | Row |
      | 1   |
      | 2   |
      | 3   |
      | 4   |
      | 5   |
      | 6   |
      | 7   |
      | 8   |
      | 9   |
      | 10  |
      | 11  |
      | 12  |
      | 13  |
      | 14  |
      | 15  |
      | 16  |
      | 17  |
      | 18  |
      | 19  |
      | 20  |

  # TASK 2
  Scenario: Home Loan Table Extraction
    When user navigates to "Home Loan" via the main menu
    Then user extracts the year on year table data and stores in excel

  # TASK 3
  Scenario Outline: Loan Calculator UI and Input Validation
    When user navigates to "Loan Calculator" via the main menu
    And user switches to the "EMI Calculator" tab
    And user tests the inputs reading from Excel sheet "LoanCalcTest" row <Row>
    Then user validates slider movements and scale changes
    When user selects EMI Scheme as "EMI in Advance" and starts from "Apr" "2026"
    And user switches to the "Loan Amount Calculator" tab
    Then user validates slider movements and scale changes

    Examples:
      | Row |
      | 1   |
      | 2   |
      | 3   |
