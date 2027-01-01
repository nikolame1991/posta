package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HomePage extends BasePage {

	// Header, navigation, and management bio locators
	private final By logoLink = By.cssSelector("h1.logo-header a");
	private final By linkAboutUs = By.cssSelector("#opstaStranaONama");
	private final By clickLinkOrgani = By.cssSelector("#cphMain_navigacijastraneusercontrol_organiUpravljanja > a");
	private final By clickManeg = By.cssSelector("#cphMain_navigacijastraneusercontrol_menadzment > a");

	private final By predsednikSkupstineBiogToggle = By.cssSelector("#predsednikSkupstineBiografijaNaslov > p > a");
	private final By showBio = By.cssSelector("#predsednikSkupstineBiografija > div");

	// Quick shipment tracking on the home page
	private final By vrstaUslugaSelect = By.cssSelector("#cphMain_cphUsluge_ddlVrstaUsluge");
	private final By brojZaPracenjeInput = By.cssSelector("#cphMain_cphUsluge_tbPratiStatus");
	private final By clickButtonPratite = By.cssSelector("#cphMain_cphUsluge_btnPratiStatus");

	// Tools -> PAK lookup (by address and by PAK number)
	private final By clickTools = By.cssSelector("#cirPiktogramAlati");
	private final By clickPak = By.cssSelector("#cphMain_pronadjitePak");
	private final By inputCity = By.cssSelector("#myInputNa");
	private final By inputStreet = By.cssSelector("#myInputUl");
	private final By inputNumber = By
			.cssSelector("#cphMain_cphAlati_pronadjitepakusercontrol_pakpoadresiusercontrol_adresa1_tbBroj");
	private final By buttonClickFind = By
			.cssSelector("#cphMain_cphAlati_pronadjitepakusercontrol_pakpoadresiusercontrol_btnPronadji");

	private final By buttonClickFindDelete = By
			.cssSelector("#cphMain_cphAlati_pronadjitepakusercontrol_pakpoadresiusercontrol_btnReset");

	private final By cityErrorMessage = By
			.cssSelector("#cphMain_cphAlati_pronadjitepakusercontrol_pakpoadresiusercontrol_adresa1_rfvTbGrad");

	private final By findPakButton = By.cssSelector("input[id*='btnPronadji']");

	private final By streetRequiredErrorMessage = By
			.cssSelector("#cphMain_cphAlati_pronadjitepakusercontrol_pakpoadresiusercontrol_adresa1_rfvTbUlica");

	private final By clickRadioButton = By.cssSelector("#cphMain_cphAlati_pronadjitepakusercontrol_rbPronadjiPoPaku");
	private final By inputViaAddressPak = By
			.cssSelector("#cphMain_cphAlati_pronadjitepakusercontrol_popakuusercontrol_tbUnosPaka");

	// TODO: Check exact button ID in DevTools (was pointing to tbUnosPaka instead
	// of search button)
	private final By clickButtonPak = By
			.cssSelector("#cphMain_cphAlati_pronadjitepakusercontrol_popakuusercontrol_tbUnosPaka");

	private final By clickRemovePak = By
			.cssSelector("#cphMain_cphAlati_pronadjitepakusercontrol_popakuusercontrol_btnReset");

	// Tools -> Delivery office (Urucenje) lookup
	private final By clickToolsUrucenje = By.cssSelector("#cphMain_pronadjiteUrucenja");
	private final By inputFieldCityPlace = By.cssSelector("#myInputNa");
	private final By inputFieldStreetPlace = By.cssSelector("#myInputUl");
	private final By clickButtonFind = By.cssSelector("#cphMain_cphAlati_btnPronadji");
	private final By inputFieldNumber = By.cssSelector("#cphMain_cphAlati_adresa1_tbBroj");
	private final By urucenjeRezultatBox = By.cssSelector("#cphMain_cphAlati_pnlGVPretragaPakaPoAdresi");
	private final By buttonClickDelete = By.cssSelector("#cphMain_cphAlati_btnReset");

	// Tools -> Shipment tracking (Pracenje posiljke)
	private final By clickLinkPosiljke = By.cssSelector("#cphMain_pratiStatusPosiljke");
	private final By clickButtonUpustvo = By.cssSelector("#cphMain_cphAlati_pracenjeposiljkeusercontrol_linkUputstvo");
	private final By displayUpustvo = By
			.cssSelector("#cphMain_cphAlati_pracenjeposiljkeusercontrol_uputstvoPreslovljavanje");
	private final By diplayQuestion = By.cssSelector("#cphMain_cphAlati_pracenjeposiljkeusercontrol_linkPitanja");
	private final By inputFieldFindPacked = By.cssSelector("#cphMain_cphAlati_pracenjeposiljkeusercontrol_txtPosiljka");
	private final By clickButtonPrati = By.cssSelector("#cphMain_cphAlati_pracenjeposiljkeusercontrol_btnPosiljka");
	private final By displayPrati = By.cssSelector("#cphMain_cphAlati_pracenjeposiljkeusercontrol_pnlRezultati");
	private final By clickButtonDeletePrati = By.cssSelector("#cphMain_cphAlati_pracenjeposiljkeusercontrol_btnObrisi");

	// Validation error locators (required fields)
	private final By displayErrorCity = By.cssSelector("#cphMain_cphAlati_adresa1_rfvTbGrad");
	private final By displayErrorStreet = By.cssSelector("#cphMain_cphAlati_adresa1_rfvTbUlica");
	private final By displayErrorStreetNumber = By.cssSelector("#cphMain_cphAlati_adresa1_rfvTbBroj");

	private final By displayErrorPosiljka = By
			.cssSelector("#cphMain_cphAlati_pracenjeposiljkeusercontrol_rfvtxtPosiljka");

	// Price calculator locators (scoped to "Paket - Srbija")
	private final By calculatorServiceDropdown = By
			.cssSelector("#cphMain_cphAlati_noviikalkulatorusercontrol_ddlPosiljka");
	private final By clickLinkPismonosneUsluge = By.cssSelector("#cphMain_pismoSrbija1");
	private final By inputFieldMasa = By.cssSelector("#cphMain_cphAlati_noviikalkulatorusercontrol_txtMasa");
	private final By inputFieldPrice = By.cssSelector("#cphMain_cphAlati_noviikalkulatorusercontrol_tbIznos");
	private final By pakesSaCheckbox = By
			.cssSelector("#cphMain_cphAlati_noviikalkulatorusercontrol_cblPosebneUsluge_0");

	private final By clickButtonIzracunati = By
			.cssSelector("#cphMain_cphAlati_noviikalkulatorusercontrol_btnIzracunaj");

	private final By displayErrorKg = By.cssSelector("#cphMain_cphAlati_noviikalkulatorusercontrol_rfvMasa");

	// --- Navigation & Home page actions ---

	// Opens the posta.rs home page
	public void openHomePage() {
		driver.get("https://www.posta.rs/");
	}

	// Checks if the main Posta logo is visible
	public boolean isLogoVisible() {
		return waitForVisible(logoLink).isDisplayed();
	}

	// Clicks the main Posta logo
	public void clickLogo() {
		click(logoLink);
	}

	// Navigates to "O nama" page
	public void linkClickAbout() {
		click(linkAboutUs);
	}

	// Navigates to "Organi upravljanja"
	public void organiLinkClick() {
		click(clickLinkOrgani);
	}

	// Navigates to "Menadzment"
	public void managClick() {
		click(clickManeg);
	}

	// Opens the president's biography accordion
	public void openBiogPresid() {
		click(predsednikSkupstineBiogToggle);
	}

	// Checks if the biography section is displayed
	public boolean bioShow() {
		return waitForVisible(showBio).isDisplayed();
	}

	// Closes the president's biography accordion
	public void closeBioPresid() {
		click(predsednikSkupstineBiogToggle);
	}

	// --- Quick tracking actions on the home page ---

	// Selects service type from dropdown by option value
	public void izaberiUsluguPoVrednosti(String value) {
		Select select = new Select(waitForVisible(vrstaUslugaSelect));
		select.selectByValue(value);
	}

	// Selects service type from dropdown by visible text
	public void izaberiUsluguPoTekstu(String vidljivTekst) {
		Select select = new Select(waitForVisible(vrstaUslugaSelect));
		select.selectByVisibleText(vidljivTekst);
	}

	// Enters tracking number into the home page quick tracking field
	public void unesiBrojZaPracenje(String broj) {
		WebElement input = waitForVisible(brojZaPracenjeInput);
		input.clear();
		input.sendKeys(broj);
	}

	// Clicks the quick tracking submit button
	public void buttonPratite() {
		click(clickButtonPratite);
	}

	// --- PAK lookup actions ---

	// Opens the Tools menu
	public void toolsCLick() {
		click(clickTools);
	}

	// Opens the PAK lookup tool
	public void pakClick() {
		click(clickPak);
	}

	// Enters city name for PAK lookup by address
	public void inputCityName(String grad) {
		WebElement cityInput = waitForVisible(inputCity);
		cityInput.clear();
		cityInput.sendKeys(grad);
	}

	// Enters street name for PAK lookup by address
	public void inputStreetName(String street) {
		WebElement streetInput = waitForVisible(inputStreet);
		streetInput.clear();
		streetInput.sendKeys(street);
	}

	// Enters street number for PAK lookup by address
	public void inputStreetNumber(String numberstreet) {
		WebElement streetInputNumber = waitForVisible(inputNumber);
		streetInputNumber.clear();
		streetInputNumber.sendKeys(numberstreet);
	}

	// Submits the PAK address search form
	public void buttonClickFind() {
		click(buttonClickFind);
	}

	// Resets/clears the PAK address search form
	public void buttonDelete() {
		click(buttonClickFindDelete);
	}

	// Checks if city required validation message is visible
	public boolean isGradGreskaVidljiva() {
		return waitForVisible(cityErrorMessage).isDisplayed();
	}

	// Returns the text of the city required validation message
	public String getGradGreskaTekst() {
		return waitForVisible(cityErrorMessage).getText().trim();
	}

	// Checks if street required validation message is visible
	public boolean isStreetErrorVisible() {
		return waitForVisible(streetRequiredErrorMessage).isDisplayed();
	}

	// Returns the text of the street required validation message
	public String getStreetErrorText() {
		return waitForVisible(streetRequiredErrorMessage).getText().trim();
	}

	// Selects the "Pronadji po PAK-u" radio button
	public void radioButton() {
		click(clickRadioButton);
	}

	// Enters PAK number into the search-by-PAK input
	public void inputViaAddressPak(String addressPak) {
		WebElement addressPakInput = waitForVisible(inputViaAddressPak);
		addressPakInput.clear();
		addressPakInput.sendKeys(addressPak);
	}

	// Submits the search-by-PAK query
	public void buttonPakClick() {
		click(clickButtonPak);
	}

	// Clears the search-by-PAK input
	public void removePakButton() {
		click(clickRemovePak);
	}

	// --- Delivery office (Urucenje) actions ---

	// Opens the Delivery office lookup tool
	public void clickButtonUrucenje() {
		click(clickToolsUrucenje);
	}

	// Enters city/municipality for delivery office lookup
	public void inputCityPlace(String opstinaGrad) {
		WebElement opstinaGradINput = waitForVisible(inputFieldCityPlace);
		opstinaGradINput.clear();
		opstinaGradINput.sendKeys(opstinaGrad);
	}

	// Enters street name for delivery office lookup
	public void inputStreetCity(String ulicaGrad) {
		WebElement ulicaGradInput = waitForVisible(inputStreet);
		ulicaGradInput.clear();
		ulicaGradInput.sendKeys(ulicaGrad);
	}

	// Enters building number for delivery office lookup
	public void fieldInputNumber(String brojZgrade) {
		WebElement brojZgradeInput = waitForVisible(inputFieldNumber);
		brojZgradeInput.clear();
		brojZgradeInput.sendKeys(brojZgrade);
	}

	// Submits the delivery office search form
	public void buttonClickFindCityPlace() {
		click(clickButtonFind);
	}

	// Checks if delivery office search results box is visible
	public boolean isUrucenjeRezultatVidljiv() {
		return waitForVisible(urucenjeRezultatBox).isDisplayed();
	}

	// Resets/clears the delivery office search form
	public void deleteButtonClick() {
		click(buttonClickDelete);
	}

	// Checks if city error is visible on delivery office form
	public boolean isCityDisplayed() {
		return waitForVisible(displayErrorCity).isDisplayed();
	}

	// Checks if street error is visible on delivery office form
	public boolean isStreetDisplayed() {
		return waitForVisible(displayErrorStreet).isDisplayed();
	}

	// Checks if street number error is visible on delivery office form
	public boolean isStreetNumberDisplayed() {
		return waitForVisible(displayErrorStreetNumber).isDisplayed();
	}

	// --- Shipment tracking (Pracenje posiljke) actions ---

	// Opens the shipment tracking tool
	public void clickButtonPratitiPosiljka() {
		click(clickLinkPosiljke);
	}

	// Toggles the tracking instructions/help section
	public void buttonClickUpustvo() {
		click(clickButtonUpustvo);
	}

	// Checks if the tracking instructions panel is visible
	public boolean isUpustvoVidljiv() {
		return waitForVisible(displayUpustvo).isDisplayed();
	}

	// Clicks the FAQ / questions link
	public void questionButtonClick() {
		click(diplayQuestion);
	}

	// Enters tracking number in the tracking tool
	public void inputPackedField(String brojPosiljke) {
		WebElement brojPosiljkeInput = waitForVisible(inputFieldFindPacked);
		brojPosiljkeInput.clear();
		brojPosiljkeInput.sendKeys(brojPosiljke);
	}

	// Submits the shipment tracking search
	public void buttonClickPrati() {
		click(clickButtonPrati);
	}

	// Checks if tracking results panel is displayed
	public boolean isPratiDisplay() {
		return waitForVisible(displayPrati).isDisplayed();
	}

	// Clears tracking results/input
	public void buttonCLickPratiDelete() {
		click(clickButtonDeletePrati);
	}

	// Checks if empty tracking number validation error is displayed
	public boolean isPosiljkaDisplayed() {
		return waitForVisible(displayErrorPosiljka).isDisplayed();
	}

	// --- Price calculator actions (Paket - Srbija) ---

	// Opens the price calculator page
	public void linkClickPismonosneUsluge() {
		click(clickLinkPismonosneUsluge);
	}

	// Selects service type from calculator dropdown by visible text
	public void selectCalcutarotService(String serviceText) {
		WebElement dropdown = waitForVisible(calculatorServiceDropdown);
		Select select = new Select(dropdown);
		select.selectByVisibleText(serviceText);
	}

	// Enters package weight in kg
	public void inputMasaField(String kgMasa) {
		WebElement kgMasaInput = waitForVisible(inputFieldMasa);
		kgMasaInput.clear();
		kgMasaInput.sendKeys(kgMasa);
	}

	// Selects the first additional service checkbox
	public void clickPakesCheckBox() {
		waitForVisible(pakesSaCheckbox);
		click(pakesSaCheckbox);
	}

	// Enters declared value/price
	public void inputPriceField(String price) {
		WebElement priceInput = waitForVisible(inputFieldPrice);
		priceInput.clear();
		priceInput.sendKeys(price);
	}

	// Clicks the Calculate (Izracunaj) button
	public void buttonClickIzracunati() {
		click(clickButtonIzracunati);
	}

	// Checks if required weight validation error (rfvMasa) is displayed
	public boolean isKgDisplayd() {
		return waitForVisible(displayErrorKg).isDisplayed();
	}
}
