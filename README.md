# SG Events Automation

## Overview
This project contains an automated test for https://events.shooters.global/

The test scenario:
1. Open the home page
2. Navigate to "Build for free"
3. Log in with test credentials
4. Wait for the builder canvas to load
5. Log out

## Technology stack
- Java 17
- Maven
- TestNG
- Playwright

## How to run
```bash
mvn clean test
```

## Credentials
Before running tests, update the credentials in `SignInTest.java`.
