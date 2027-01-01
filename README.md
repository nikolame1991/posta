# posta.rs — Selenium & TestNG UI Automation Suite

Automated UI test suite for **posta.rs** built with **Java**, **Selenium WebDriver**, **TestNG**, **Maven**, and the **Page Object Model (POM)** with thread-safe `DriverFactory` setup.

## Tech Stack
- **Language:** Java (JDK 21)
- **Test Framework:** TestNG
- **Browser Automation:** Selenium WebDriver (`ChromeDriver`, `ChromeOptions`)
- **Build Tool:** Maven (`pom.xml`)
- **IDE / VCS:** Eclipse IDE, Git / GitHub

## Project Structure
- `src/main/java/driver/DriverFactory.java` — thread-safe `ThreadLocal<WebDriver>` lifecycle (`--start-maximized`, `initDriver`, `getDriver`, `quitDriver`)
- `src/main/java/pages/BasePage.java` — shared `WebDriver`, `WebDriverWait` (30s explicit wait), and helper actions (`waitForVisible`, `click`, `type`)
- `src/main/java/pages/HomePage.java` — locators and page actions for navigation, quick tracking, PAK/address lookup, delivery info, shipment tracking, and the price calculator
- `src/test/java/tests/BaseTest.java` — `@BeforeMethod` / `@AfterMethod` TestNG setup and teardown
- `src/test/java/tests/HomeTest.java` — TestNG test suite (`HomeTest extends BaseTest`, 15 test methods)

## Covered Scenarios (`HomeTest`)
- **Header & Navigation**
  - `testHomePageLogoIsVisible` — logo visibility check and click
  - `clickLinkNavigation` — navigation to *O nama* (`posta-danas.aspx`), *Organi*, biography toggle, management link, and quick tracking flow
- **Pronađite — PAK & Address Search**
  - `toolsLink` — PAK lookup for *Novi Sad*, *Stevana Mokranjac 123*
  - `toolsLinkDelete` — reset/delete action after PAK search
  - `cityError` — validation message & text check for missing city (`Обавезно поље!`)
  - `streetEmptyError` — validation message & text check for missing street (`Обавезно поље!`)
  - `clickRadioButtonPak` — *Pronađi po PAK-u* radio flow (`123456`)
  - `clickRadioButtonPakRemove` — clearing PAK radio input
- **Pronađite — Uručenje (Delivery)**
  - `clickUrucenjeLink` — delivery lookup for *Novi Sad*, *Bulevar oslobođenja 4*
  - `clickUrucenjeLinkErrorEmpty` — required-field checks for city, street, and street number
  - `clickUrucenjeLinkButtonDelete` — clearing delivery results
- **Praćenje pošiljke (Tracking)**
  - `testPratiPosiljka` — help modal check, FAQ link, tracking number entry (`LZ493763975CN`), submit, result check, delete
  - `testPratiPosiljkaError` — error validation on empty tracking submit
- **Kalkulator cena (Scoped up to *Paket - Srbija*)**
  - `testPismonosneUsluge` — service selection (`Пакет - Србија`), weight (`15`), package checkbox, price (`1000`), and *Izračunaj*
  - `testMasaError` — validation check (`rfvMasa`) when weight is left empty

## Scope & Known Notes
- Price calculator automation is intentionally scoped up to **Paket - Srbija** (including checkbox and weight validation), without expanding into every international/post-express branch or live carrier tracking edge cases.
- In `HomePage.java`, `clickButtonPak` has a locator note to verify the exact button ID in DevTools before relying on the *Pronađi po PAK-u* submit step.
- `clickUrucenjeLink` and `clickUrucenjeLinkButtonDelete` currently invoke `isUrucenjeRezultatVidljiv()` without wrapping it in an `Assert.assertTrue(...)`.

## Running Tests
```bash
mvn test
