# PetStore API Automation Testing (Postman & Rest Assured)
_____________________
## 1.Project Overview
This project is an API Automation Testing framework for the Swagger PetStore API, where 
the APIs were first tested manually using Postman, then automated using Rest Assured 
with Java and TestNG.

## 2.Key Features
______________________
**API Test Framework**:Built using Rest Assured with Java to automate RESTful API testing.
**Manual + Automation Testing**:APIs were first validated manually using Postman, then automated using Rest Assured.
**Layered Architecture**  
  Follows a clean structure with separate layers for:
  - Base configuration
  - API Endpoints
  - Request Payloads (POJOs)
  - Test Classes
  - Utilities (Logging)
**Logging**: Logs to track execution details and test results.
**Reporting**: Integrates Allure Reports for detailed test execution reports.

## 3.Tools & Technologies
__________________________
**Postman**: for manual API testing and request validation
**Rest Assured**: for API automation
**TestNG**: test execution and test management
**Hamcrest**: assertions
**Maven**: dependency management
