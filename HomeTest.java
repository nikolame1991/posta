package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import driver.DriverFactory;
import pages.HomePage;

public class HomeTest extends BaseTest {

	// Verify that the Posta logo is visible and clickable on the home page
	@Test
	public void testHomePageLogoIsVisible() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();

		Assert.assertTrue(homePage.isLogoVisible(), "Logo Poste nije vidljiv na pocetnoj strani");

		homePage.clickLogo();
	}

	// Verify header navigation links, biography toggle, and quick tracking input
	@Test
	public void clickLinkNavigation() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.linkClickAbout();

		Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("posta-danas.aspx"),
				"Nije otvorena stranica O nama nakon klika na link.");

		homePage.organiLinkClick();
		homePage.openBiogPresid();
		Assert.assertTrue(homePage.bioShow(), "Biografija se nije otvorila");

		homePage.closeBioPresid();
		homePage.managClick();
		homePage.clickLogo();

		homePage.izaberiUsluguPoVrednosti("1");

		homePage.unesiBrojZaPracenje("lz493763975cn");
		homePage.buttonPratite();
	}

	// Positive PAK search by city, street, and street number
	@Test
	public void toolsLink() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.pakClick();
		homePage.inputCityName("Novi Sad");

		Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("pak"),
				"Nije otvorena stranica za pretragu PAK-a nakon klika na PAK.");

		homePage.inputStreetName("Stevana Mokranjac");
		homePage.inputStreetNumber("123");
		homePage.buttonClickFind();
	}

	// Reset/clear fields after entering PAK search data
	@Test
	public void toolsLinkDelete() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.pakClick();
		homePage.inputCityName("Novi Sad");

		Assert.assertTrue(DriverFactory.getDriver().getCurrentUrl().contains("pak"),
				"Nije otvorena stranica za pretragu PAK-a nakon klika na PAK.");

		homePage.inputStreetName("Stevana Mokranjac");
		homePage.inputStreetNumber("123");
		homePage.buttonDelete();
	}

	// Negative PAK search: missing city triggers required field error
	@Test
	public void cityError() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.pakClick();

		homePage.buttonClickFind();

		Assert.assertTrue(homePage.isGradGreskaVidljiva(), "Poruka o obaveznom polju za grad se nije pojavila.");
		Assert.assertEquals(homePage.getGradGreskaTekst(), "Обавезно поље!",
				"Tekst poruke za obavezno polje grada nije ocekivan.");
	}

	// Negative PAK search: missing street triggers required field error
	@Test
	public void streetEmptyError() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.pakClick();
		homePage.inputCityName("Novi Sad");
		homePage.buttonClickFind();

		Assert.assertTrue(homePage.isStreetErrorVisible(), "Poruka o obaveznom polju za ulicu se nije pojavila.");
		Assert.assertEquals(homePage.getStreetErrorText(), "Обавезно поље!",
				"Tekst poruke za obavezno polje ulice nije ocekivan.");
	}

	// Search by PAK number using radio button option
	@Test
	public void clickRadioButtonPak() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.pakClick();
		homePage.radioButton();
		homePage.inputViaAddressPak("123456");
		homePage.buttonPakClick();
	}

	// Clear PAK number input after selecting radio button option
	@Test
	public void clickRadioButtonPakRemove() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.pakClick();
		homePage.radioButton();
		homePage.inputViaAddressPak("123456");
		homePage.removePakButton();
	}

	// Positive delivery office (Urucenje) lookup by address
	@Test
	public void clickUrucenjeLink() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.clickButtonUrucenje();
		homePage.inputCityPlace("Novi Sad");
		homePage.inputStreetCity("Bulevar oslobođenja");
		homePage.fieldInputNumber("4");

		homePage.buttonClickFindCityPlace();
		homePage.isUrucenjeRezultatVidljiv();
	}

	// Negative delivery office lookup: empty fields trigger validation errors
	@Test
	public void clickUrucenjeLinkErrorEmpty() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.clickButtonUrucenje();
		homePage.buttonClickFindCityPlace();

		Assert.assertTrue(homePage.isCityDisplayed(), "Fali poruka za grad.");
		Assert.assertTrue(homePage.isStreetDisplayed(), "Fali poruka za ulicu.");
		Assert.assertTrue(homePage.isStreetNumberDisplayed(), "Fali poruka za broj.");
	}

	// Reset/clear delivery office search results
	@Test
	public void clickUrucenjeLinkButtonDelete() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.clickButtonUrucenje();
		homePage.inputCityPlace("Novi Sad");
		homePage.inputStreetCity("Bulevar oslobođenja");
		homePage.fieldInputNumber("4");

		homePage.buttonClickFindCityPlace();
		homePage.isUrucenjeRezultatVidljiv();
		homePage.deleteButtonClick();
	}

	// Positive shipment tracking flow including help modal and delete action
	@Test
	public void testPratiPosiljka() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.clickButtonPratitiPosiljka();
		homePage.buttonClickUpustvo();
		Assert.assertTrue(homePage.isUpustvoVidljiv(), "Upustvo za pracenje posilje se nije prikazalo.");
		homePage.buttonClickUpustvo();
		homePage.questionButtonClick();
		homePage.inputPackedField("LZ493763975CN");
		homePage.buttonClickPrati();
		Assert.assertTrue(homePage.isPratiDisplay(), "Pracenje posiljke se nije prikazalo");
		homePage.buttonCLickPratiDelete();
	}

	// Negative shipment tracking: submitting empty tracking number shows error
	@Test
	public void testPratiPosiljkaError() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.clickButtonPratitiPosiljka();
		homePage.buttonClickPrati();
		Assert.assertTrue(homePage.isPosiljkaDisplayed(), "Fali poruka za posiljku.");
	}

	// Positive price calculator flow for "Paket - Srbija"
	@Test
	public void testPismonosneUsluge() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.linkClickPismonosneUsluge();

		homePage.selectCalcutarotService("Пакет - Србија");
		homePage.inputMasaField("15");
		homePage.clickPakesCheckBox();
		homePage.inputPriceField("1000");
		homePage.buttonClickIzracunati();
	}

	// Negative price calculator flow: empty weight triggers validation error
	// (rfvMasa)
	@Test
	public void testMasaError() {
		HomePage homePage = new HomePage();
		homePage.openHomePage();
		homePage.toolsCLick();
		homePage.linkClickPismonosneUsluge();

		homePage.selectCalcutarotService("Пакет - Србија");
		homePage.inputMasaField("");
		homePage.buttonClickIzracunati();

		Assert.assertTrue(homePage.isKgDisplayd(), "Fali poruka za masu.");
	}
}
