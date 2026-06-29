# 🤖 AI Test Case Generator

An AI-powered Java application that automatically generates comprehensive manual test cases from Jira user stories using **Google Gemini AI**.

The application connects to Jira, extracts user stories and acceptance criteria, sends the requirements to Gemini AI, generates professional QA test cases, and exports them into a formatted Excel document.

---

## 🚀 Features

* ✅ Fetch User Stories directly from Jira using REST API
* ✅ Parse Atlassian Document Format (ADF)
* ✅ AI-powered Test Case Generation using Google Gemini AI
* ✅ Generate:

  * Positive Test Cases
  * Negative Test Cases
  * Validation Test Cases
  * Backend/API Test Scenarios
* ✅ Export test cases to Excel using Apache POI
* ✅ Modular Java Architecture
* ✅ Factory Design Pattern for AI provider integration
* ✅ Log4j2 Logging
* ✅ Maven Project Structure

---

## 🏗️ Project Architecture

```
               +----------------+
               |     Jira API   |
               +--------+-------+
                        |
                        |
                Fetch User Story
                        |
                        v
              +-------------------+
              |   Jira Service    |
              +-------------------+
                        |
                Parse ADF Document
                        |
                        v
             +--------------------+
             |   Prompt Builder   |
             +--------------------+
                        |
          Generate AI Prompt
                        |
                        v
             +--------------------+
             |  Gemini AI Service |
             +--------------------+
                        |
            AI Generated Test Cases
                        |
                        v
             +--------------------+
             | TestCase Parser    |
             +--------------------+
                        |
             Java Objects
                        |
        +---------------+---------------+
        |                               |
        v                               v
 Excel Exporter                Console Output
```

---

# 📂 Project Structure

```
AI-TestCase-Generator
│
├── src
│   ├── main
│   │   ├── java
│   │   │   ├── ai
│   │   │   ├── config
│   │   │   ├── dto
│   │   │   ├── export
│   │   │   ├── jira
│   │   │   ├── model
│   │   │   ├── parser
│   │   │   └── Main.java
│   │
│   └── resources
│       ├── config.properties.example
│       └── log4j2.xml
│
├── pom.xml
└── README.md
```

---

# ⚙️ Tech Stack

| Technology       | Purpose                 |
| ---------------- | ----------------------- |
| Java 17          | Programming Language    |
| Maven            | Build Tool              |
| REST Assured     | Jira REST API           |
| Jackson          | JSON Parsing            |
| Google Gemini AI | AI Test Case Generation |
| Apache POI       | Excel Export            |
| Log4j2           | Logging                 |
| Git              | Version Control         |
| GitHub           | Source Code Hosting     |

---

# 📋 Workflow

```
Jira Story
      │
      ▼
ADF Parsing
      │
      ▼
Prompt Builder
      │
      ▼
Gemini AI
      │
      ▼
Generated Test Cases
      │
      ▼
Parser
      │
      ▼
Excel Report
```

---

# 📊 Example Generated Test Case

| Field           | Value                                             |
| --------------- | ------------------------------------------------- |
| Test Case ID    | TC001                                             |
| Category        | Positive                                          |
| Title           | Verify successful login                           |
| Precondition    | Registered user exists                            |
| Test Data       | Valid Email / Password                            |
| Steps           | Open Login Page → Enter Credentials → Click Login |
| Expected Result | User navigates to Dashboard                       |
| Priority        | High                                              |
| Severity        | Critical                                          |

---

# 📈 Current Capabilities

* Positive Test Cases
* Negative Test Cases
* Validation Scenarios
* Backend Scenarios
* Priority Assignment
* Severity Assignment
* Test Data Generation
* Excel Report Generation

---

# 🔮 Future Enhancements

* Boundary Value Analysis (BVA)
* Equivalence Partitioning
* Security Test Cases
* Performance Test Cases
* API Test Case Generation
* Database Validation Scenarios
* Bulk Jira Story Processing
* TestRail Integration
* Zephyr Integration
* JavaFX Desktop UI
* Multiple AI Providers (Gemini, OpenAI, Azure OpenAI)
* AI-powered Test Case Deduplication

---

# ▶️ Getting Started

## Clone Repository

```bash
git clone https://github.com/supraj-subbu/AI-TestCase-Generator.git
```

## Navigate

```bash
cd AI-TestCase-Generator
```

## Configure

Create

```
src/main/resources/config.properties
```

using

```
config.properties.example
```

Add

* Jira URL
* Jira Email
* Jira API Token
* Gemini API Key

---

## Run

```bash
mvn clean install
mvn exec:java
```

---

# 💡 Design Patterns Used

* Factory Pattern
* DTO Pattern
* Service Layer Pattern
* Parser Pattern
* Configuration Driven Design

---

# 👨‍💻 Author

**Supraj Peddapally**

QA Engineer | Manual Testing | Automation Testing | AI in Software Testing

GitHub:
https://github.com/supraj-subbu

LinkedIn:
(Add your LinkedIn profile)

---

# ⭐ If you like this project

Please consider giving it a ⭐ on GitHub.

It helps others discover the project and supports my work.
