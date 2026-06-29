package com.supraj.ai.ai;

public class MockAIService implements AIService {

    @Override
    public String generateTestCases(String prompt) {

        return """
TC001

Title:
Verify successful login

Precondition:
Registered user exists

Steps:
1. Open Login Page
2. Enter valid email
3. Enter valid password
4. Click Login

Expected Result:
User should be redirected to Dashboard.

Priority:
High

------------------------------------

TC002

Title:
Verify invalid password

Precondition:
Registered user exists

Steps:
1. Enter valid email
2. Enter invalid password
3. Click Login

Expected Result:
Display 'Invalid Credentials'

Priority:
High

------------------------------------

TC003

Title:
Verify empty fields

Precondition:
Login page is opened

Steps:
1. Leave email empty
2. Leave password empty
3. Click Login

Expected Result:
Validation messages should appear.

Priority:
Medium
""";
    }
}