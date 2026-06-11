# GUI Elements Natural Automation Project

This is a fresh Selenium Java Maven project for:

https://testautomationpractice.blogspot.com/2018/09/automation-form.html

## Flow

The test runs in a natural demo style:

1. First it fills the left-side/main form sections.
2. Then it handles right-side/advanced sections.
3. It uses slow typing and readable pauses so the viewer can understand each section.
4. Advanced sections use safe methods so one optional/changed locator does not stop the full demo.

## Project Structure

```text
GuiElementsNaturalAutomation
├── pom.xml
├── testng.xml
├── src/test/java
│   ├── base
│   │   └── BaseTest.java
│   ├── pages
│   │   └── GuiElementsPage.java
│   ├── tests
│   │   └── GuiElementsNaturalTest.java
│   └── utils
│       └── WaitUtils.java
└── src/test/resources
    └── testdata
        └── sample-upload.txt
```

## File Roles

### pom.xml
Manages Maven dependencies such as Selenium, TestNG, WebDriverManager, and SLF4J simple logger.

### testng.xml
Runs the test class:

```text
tests.GuiElementsNaturalTest
```

### BaseTest.java
Launches Chrome, opens the application URL, provides pause method, and closes browser after test.

### WaitUtils.java
Contains reusable wait, scroll, click, type, slow type, and demo pause methods.

### GuiElementsPage.java
Page Object Model class. It contains all locators and methods for form fields, dropdowns, alerts, mouse hover, drag-drop, slider, SVG, scrolling dropdown, pagination table, form sections, and Shadow DOM.

### GuiElementsNaturalTest.java
Main TestNG test class. It calls page methods in natural order: left-side/main sections first, then right-side/advanced sections.

## How to Run

### Option 1: Command Line

```bash
mvn clean test
```

### Option 2: Eclipse

1. Import project as Maven project.
2. Right-click `testng.xml`.
3. Select `Run As -> TestNG Suite`.

## Notes

- If the website changes an advanced component locator, the safe method logs the skipped section and continues.
- The important form validations remain as TestNG assertions.
- The test prints every section name in the console so you can see what executed.
