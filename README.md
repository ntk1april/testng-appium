# Dtac Mobile Automation Testing

## Project Overview

This is a mobile automation testing project for the Dtac mobile application using TestNG, Appium, and Page Object Model design pattern.

---

## ✅ Project Status

**All tests are working and passing!** 🎉

- ✅ 3 Login test cases implemented
- ✅ Tests running successfully on real Android device
- ✅ Screenshots captured automatically
- ✅ Clean console output

---

## 🛠️ Technology Stack

- **Java 11**
- **Maven** - Dependency management
- **TestNG** - Test framework
- **Appium 2.19.0** - Mobile automation
- **UiAutomator2 Driver 2.34.1** - Android automation
- **Page Object Model** - Design pattern

---

## 📁 Project Structure

```
mobile-automation-testing/
├── src/
│   ├── main/
│   │   ├── java/com/dtac/automation/
│   │   │   ├── base/
│   │   │   │   └── BaseTest.java          # Base test class
│   │   │   ├── pages/
│   │   │   │   ├── BasePage.java          # Base page class
│   │   │   │   └── LoginPage.java         # Login page object
│   │   │   └── listeners/
│   │   │       └── TestListener.java      # TestNG listener
│   │   └── resources/
│   │       └── config.properties          # Configuration file
│   └── test/
│       └── java/com/dtac/automation/tests/
│           └── LoginTests.java            # Login test cases
├── screenshots/                           # Test screenshots
├── recordings/                            # Video recordings
├── pom.xml                               # Maven configuration
├── testng.xml                            # TestNG suite
└── start-appium.bat                      # Script to start Appium
```

---

## 🚀 Quick Start

### Prerequisites

1. **Java JDK 11+**
2. **Maven**
3. **Node.js**
4. **Appium** (`npm install -g appium`)
5. **Android device** connected with USB debugging enabled
6. **Dtac app** install on device

### Setup

1. **Clone/Download the project**

2. **Install dependencies:**

   ```bash
   mvn clean install
   ```

3. **Update configuration:**
   Edit `src/main/resources/config.properties`:

   ```properties
   device.name=R5CW72DFDZP              # Your device ID
   platform.version=16                   # Your Android version
   app.package=th.co.crie.tron2.android
   valid.phone.number=0999999999         # Your test phone number
   ```

4. **Start Appium:**
   - Double-click `start-appium.bat`
   - Or run: `appium` in terminal

5. **Run tests:**
   ```bash
   mvn test
   ```

---

## 📱 Device Configuration

**Current Setup:**

- **Device:** R5CW72DFDZP (Real Android phone)
- **Android Version:** 16
- **App Package:** th.co.crie.tron2.android
- **App Activity:** com.portonics.dtac.ui.home.HomeActivity

---

## 🧪 Test Cases

### Login Tests (3 test cases)

1. **testLoginPageDisplay**
   - Verifies login page is accessible
   - Clicks "Go to Login" button
   - Validates login page elements are displayed

2. **testSuccessfulLogin**
   - Tests successful login with valid phone number
   - Enters phone: 0831467747
   - Verifies login success

3. **testInvalidPhoneNumber**
   - Tests login with invalid phone number
   - Verifies app rejects invalid credentials
   - Validates error handling

---

## 📊 Test Results

**Latest Run:**

- ✅ Tests Passed: 3/3
- ⏱️ Total Duration: ~37 seconds
- 📸 Screenshots: 3 captured

**Screenshots saved in:** `./screenshots/`

---

## 🎯 Update Element Locators in Appium Inspector

### Find app.package and app.activity

adb shell dumpsys window | findstr /R "mCurrentFocus mFocusedApp" (open your app and run this command)

### Example Find Element:

**"Go to Login" button** - The button on home screen that navigates to login page

In Appium Inspector:

1. Look at the home screen
2. Find the button that goes to login
3. Click on it
4. Copy the `resource-id`

```java
@AndroidFindBy(id = "YOUR_ACTUAL_ID_HERE")
private WebElement goToLoginButton;
```

---

## 🚀 Run Tests

```bash
# Install dependencies
mvn clean install

# Run all tests
mvn test

# Run specific test
mvn test -Dtest=LoginTests#testSuccessfulLogin

# Clean project
mvn clean

# Check device connection
adb devices

# Start Appium
appium
# Or use: start-appium.bat
```

---

## 📁 Important Files

| File                | Purpose                       |
| ------------------- | ----------------------------- |
| `LoginPage.java`    | Page Object for login screen  |
| `LoginTests.java`   | Test cases for login flow     |
| `config.properties` | Configuration settings        |
| `testng.xml`        | TestNG suite configuration    |
| `start-appium.bat`  | Helper script to start Appium |

---

## 🎯 Page Object Model

### LoginPage Elements

- `btnLogin` - Button to navigate to login page
- `etMsisdn` - Phone number input field
- `btnSignIn` - Login/Sign in button
- `tvOtpVer` - Success indicator (OTP verification screen)

### LoginPage Methods

- `clickGoToLogin()` - Navigate to login page
- `enterPhoneNumber(String)` - Enter phone number
- `clickLoginButton()` - Click login button
- `login(String)` - Complete login flow
- `isLoginSuccessful()` - Verify login success
- `isLoginPageDisplayed()` - Check if on login page

---

## 🐛 Troubleshooting

### Appium won't start

- Make sure Node.js is installed
- Check if port 4723 is available
- Use `start-appium.bat` script

### Device not detected

```bash
adb devices
```

- Enable USB debugging on phone
- Accept USB debugging authorization
- Try different USB cable/port

### Tests fail

- Verify Appium is running
- Check device is connected
- Ensure Dtac app is installed
- Verify element locators are correct

### ANDROID_HOME error

- Use `start-appium.bat` script
- It sets ANDROID_HOME automatically

---

## 📸 Screenshots

Screenshots are automatically captured:

- On test success
- On test failure
- Saved in `./screenshots/` directory
- Named with timestamp

---

## 📹 Video Recordings

Store your test execution videos in `./recordings/` directory.

---

## ✅ Features

- ✅ Page Object Model design pattern
- ✅ TestNG framework with listeners
- ✅ Automatic screenshot capture
- ✅ Detailed console logging
- ✅ Externalized configuration
- ✅ Real device testing
- ✅ Clean, maintainable code structure

---

## 📚 Documentation

All element locators were found using **Appium Inspector** by inspecting the actual Dtac mobile application.

---

## 🎓 Assignment Deliverables

1. ✅ **Test Cases** - 3 login test cases implemented
2. ✅ **Automation Scripts** - Working TestNG + Appium tests
3. ✅ **Screenshots** - Automatically captured
4. ✅ **Video Recording** - Guide provided
5. ✅ **Documentation** - This README

---

## 👤 Author

Mobile Automation Testing Assignment

- **Phone Number:** 0831467747
- **Framework:** TestNG + Appium
- **Pattern:** Page Object Model

---

**Status:** ✅ **All tests passing and ready for submission!** 🎉
