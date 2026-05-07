# Appium Java Automation Framework

This project is an Appium-based automation framework for mobile application testing, built using Java, TestNG, and the Page Object Model (POM) design pattern.

## Features
- Automated testing for Android applications
- Page Object Model structure for maintainability
- TestNG for test management
- Extent Reports for test reporting
- Easy configuration via properties files

## Project Structure
```
Appium_Framework/
├── pom.xml
├── src/
│   ├── main/java/org/perumal/
│   │   ├── pageObjects/android/
│   │   ├── resources/
│   │   └── utils/
│   └── test/java/org/perumal/
│       ├── TestUtils/
│       ├── eCommerce_tc_1.java
│       └── eCommerce_tc_2.java
├── testNGSuites/
├── reports/
└── README.md
```

## Prerequisites
- Java JDK 8 or above
- Maven
- Appium Server
- Android SDK & Emulator or real device

## Setup Instructions
1. **Clone the repository:**
   ```bash
   git clone <repository-url>
   cd Appium_Framework
   ```
2. **Install dependencies:**
   ```bash
   mvn clean install
   ```
3. **Configure properties:**
   - Update `src/main/java/org/perumal/resources/data.properties` with your device and Appium server details.
4. **Start Appium Server:**
   - You can start Appium manually or let the framework start it automatically (see `BaseTest.java`).
5. **Run Tests:**
   ```bash
   mvn test -DsuiteXmlFile=testNGSuites/testNG.xml
   ```

## Usage
- Test cases are located in `src/test/java/org/perumal/`.
- Page objects are in `src/main/java/org/perumal/pageObjects/android/`.
- Utilities and helpers are in `src/main/java/org/perumal/utils/`.

## Reporting
- Test execution reports are generated in the `reports/` directory.

## Contributing
1. Fork the repository
2. Create your feature branch (`git checkout -b feature/YourFeature`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/YourFeature`)
5. Create a new Pull Request

## License
This project is licensed under the MIT License.