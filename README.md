# Jenkins + Java + RestAssured + Allure Login Demo

A small training project for learning GitHub + Jenkins CI pipelines, Java, Maven, REST API testing with RestAssured, and Allure test metadata.

## Project overview

This project includes:
- A simple browser login page at `/`.
- A demo login API at `POST /api/login`.
- RestAssured + JUnit 5 tests for successful login, invalid password, empty credentials, and login-page availability.
- Allure annotations and generated raw results in `target/allure-results`.
- A Jenkins declarative pipeline in `Jenkinsfile`.

> Training project only. The demo credentials and token are hard-coded and are NOT secure. Do not deploy this application publicly or use real passwords.

## Requirements

- Java JDK 17
- Apache Maven 3.8+
- Git
- Jenkins with a JDK 17 tool installation and Maven tool installation configured

Check your local setup:

```bash
java -version
mvn -version
git --version
```

## Run locally

From the project root (the directory containing `pom.xml`):

```bash
mvn clean test
```

The application starts automatically on a random local port during tests. Maven exits with a success or failure status.

To run the login page manually:

```bash
mvn spring-boot:run
```

Open `http://localhost:8080`.

Demo credentials:

- Username: `student`
- Password: `Password123`

API endpoint:

```http
POST http://localhost:8080/api/login
Content-Type: application/json
```

Successful request:

```json
{
  "username": "student",
  "password": "Password123"
}
```

Expected status: `200 OK`.

Invalid credentials return `401 Unauthorized`. Missing or blank credentials return `400 Bad Request`.

## Allure report

After `mvn clean test`, raw Allure results are generated in:

```text
target/allure-results/
```

To create and view an HTML report, install the Allure command-line tool and run:

```bash
allure serve target/allure-results
```

Jenkins can archive `target/allure-results`. To publish a formatted report in Jenkins, install and configure the Jenkins **Allure** plugin, then add an Allure report publishing step to the pipeline. The provided Jenkinsfile deliberately keeps the basic pipeline portable and archives the raw results.

## Upload to GitHub

Create an empty repository on GitHub. From the project root:

```bash
git init
git add .
git commit -m "Initial Java RestAssured Allure login project"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```

If `origin` already exists, update it instead of adding it again:

```bash
git remote set-url origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
```

## Configure Jenkins

1. Install/configure JDK 17 on the Jenkins agent.
2. In **Manage Jenkins → Tools**, add a JDK installation named exactly `JDK17`.
3. Add a Maven installation named exactly `Maven3`.
4. Ensure the Jenkins agent can access GitHub and download Maven dependencies.
5. Select **New Item → Pipeline**.
6. Choose **Pipeline script from SCM**.
7. Select **Git**, enter your repository URL, and select branch `*/main`.
8. Set Script Path to `Jenkinsfile`, save, and click **Build Now**.

The Jenkinsfile uses `sh`, suitable for a Linux Jenkins agent. For a Windows agent, replace `sh 'mvn -B clean test'` with `bat 'mvn -B clean test'`.

### Optional: Publish Allure HTML report in Jenkins

1. Install the Jenkins **Allure** plugin.
2. Configure the Allure command-line installation under **Manage Jenkins → Tools** if your plugin version requires it.
3. Add a post-build/pipeline Allure publishing step using `target/allure-results` as the results path.

Plugin configuration differs between Jenkins versions, so consult the installed plugin's Pipeline Syntax generator.

## Suggested learning exercises

1. Change a test password and observe a failing test.
2. Add tests for missing username, missing password, and unknown username.
3. Add `@Step`, `@Attachment`, and more Allure metadata.
4. Create separate Jenkins stages for Checkout, Build, Test, and Report.
5. Add a GitHub webhook to trigger builds on each push.
6. Add a test parameter or environment variable and pass it from Jenkins.
7. Intentionally break a test and inspect the Jenkins console and JUnit report.

## Project structure

```text
jenkins-restassured-allure-login/
├── Jenkinsfile
├── pom.xml
├── README.md
├── .gitignore
└── src
    ├── main
    │   ├── java/com/learning/login
    │   │   ├── LoginDemoApplication.java
    │   │   └── LoginController.java
    │   └── resources/templates/login.html
    └── test
        └── java/com/learning/login/LoginApiTest.java
```
# allure-jenkin-test
