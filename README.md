# Selenium ChromeOptions – Multiple Tabs Example

## 📖 Overview
This project shows how to use **Selenium WebDriver with ChromeOptions** in Java to:
- Configure Chrome browser settings
- Launch Chrome locally
- Open multiple tabs in a single Chrome window
- Switch between tabs and retrieve page titles

The example is designed for beginners learning Selenium automation.

---

## 🛠️ Technologies Used
- Java
- Selenium WebDriver
- Google Chrome
- ChromeDriver

---

## ⚙️ ChromeOptions Used
The following Chrome command-line arguments are applied:

- `--disable-gpu`
- `--disable-extensions`
- `--disable-notifications`
- `--incognito`
- `--remote-allow-origins=*`
- `--window-size=1920,1080`

> Note: Headless mode is intentionally not used so that tabs are visible.

---

## 📂 Project Structure
ChromeOptionsExample
│
├── src
│ └── ChromeOptionsExample.java
│
└── README.md
---

## ▶️ How the Program Works
1. ChromeOptions are configured with multiple arguments
2. Chrome browser is launched using Selenium WebDriver
3. First tab opens Google
4. Additional tabs open YouTube and GitHub using JavaScript
5. Selenium switches between tabs and prints page titles

---

## 💻 Sample Code
```java
ChromeOptions options = new ChromeOptions();
options.addArguments(
    "--disable-gpu",
    "--disable-extensions",
    "--disable-notifications",
    "--incognito",
    "--remote-allow-origins=*",
    "--window-size=1920,1080"
);

WebDriver driver = new ChromeDriver(options);
driver.get("https://www.google.com");
