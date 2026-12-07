Feature: OrangeHRM Login and Employee Management
  As a user of OrangeHRM
  I want to login and manage employees
  So that I can perform HR administration tasks

  Background:
    Given I am on the OrangeHRM login page

  @smoke @login @TC001_Login
  Scenario: Successful login with valid credentials
    When I enter username "Admin"
    And I enter password "admin123"
    And I click the login button
    Then I should be redirected to the dashboard
    And I should see the dashboard page header

  @smoke @navigation @TC002_navigation
  Scenario: Navigate to PIM module
    When I login with username "Admin" and password "admin123"
    And I navigate to the "PIM" module
    Then I should be on the "PIM" module page

  @smoke @search @TC003_Search
  Scenario: Search for an employee
    When I login with username "Admin" and password "admin123"
    And I navigate to the "PIM" module
    And I search for employee "Admin"
    Then I should see employee records displayed

  @regression @login @TC004_login
  Scenario: Login with invalid credentials
    When I enter username "InvalidUser"
    And I enter password "wrongpassword"
    And I click the login button
    Then I should see login error message for invalid credentials

  @regression @logout @TC005_logout
  Scenario: User logout functionality
    When I login with username "Admin" and password "admin123"
    Then I should be redirected to the dashboard
    When I logout from the application
    Then I should be redirected to the login page
