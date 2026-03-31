# TestAutomation

Hybrid UI + API automation framework built with Java, Selenium, TestNG, and Rest Assured.

## Repository
GitHub repository:
`https://github.com/sathiyakumGH/TestAutomation.git`

## Project scope
This project covers:
- UI smoke automation for Sauce Demo
- API automation for Restful Booker
- JSON data-driven testing
- JSON schema validation
- Screenshot and HTML capture on UI failure

## Tech stack
- Java
- Maven
- Selenium WebDriver
- TestNG
- Rest Assured
- Jackson

## Project structure
```text
src
├── main
│   └── java
│       ├── api
│       ├── pages
│       └── utils
└── test
    ├── java
    │   ├── base
    │   ├── listeners
    │   └── tests
    │       ├── api
    │       └── ui
    └── resources
        ├── schemas
        └── testdata
```

## UI smoke coverage
- Valid login
- Add single item to cart
- Add two items to cart
- Remove item from cart
- Checkout happy path
- Locked out user negative test

## API coverage
- Positive create booking
- Negative malformed request
- Boundary booking with zero price / same-day dates
- Data-driven booking creation from JSON
- Schema validation for booking creation

## Test data
All UI and API input data is externalized under:
- `src/test/resources/testdata`

## Run tests
```bash
mvn clean test
```

## Failure artifacts
UI failures save:
- Screenshot
- HTML page source

Artifacts are stored under:
```text
target/artifacts
```

## Push to GitHub
```bash
git init
git add .
git commit -m "Initial commit - test automation suite"
git branch -M main
git remote add origin https://github.com/sathiyakumGH/TestAutomation.git
git push -u origin main
```

## If the remote already exists
```bash
git remote set-url origin https://github.com/sathiyakumGH/TestAutomation.git
git add .
git commit -m "Update automation suite"
git push -u origin main
```
