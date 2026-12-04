/*
 * Copyright 2026 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package uk.gov.hmrc.ui.pages

import com.typesafe.scalalogging.LazyLogging
import org.openqa.selenium.support.ui.{ExpectedConditions, FluentWait, Wait, WebDriverWait}
import org.openqa.selenium.{By, JavascriptExecutor, WebDriver, WebElement}
import org.scalatest.concurrent.Eventually
import org.scalatest.matchers.must.Matchers
import uk.gov.hmrc.selenium.component.PageObject
import uk.gov.hmrc.selenium.webdriver.Driver
import uk.gov.hmrc.ui.driver.BrowserDriver

import java.time.Duration
import scala.util.Random
import java.time.LocalDate
import java.time.temporal.ChronoUnit

trait BasePage extends PageObject with Eventually with Matchers with LazyLogging with BrowserDriver {

  /** Implicit wait */
  implicit def w: WebDriverWait = new WebDriverWait(driver, Duration.ofSeconds(30))

  logger.info(
    s"Instantiating Browser: ${sys.props.getOrElse("browser", "'browser' System property not set. This is required")}"
  )

  /** Locator values */
  object Locators {
    val btnContinue             = ".govuk-button"
//    val btnContinue             = "//*[contains(@class,'govuk-button') and normalize-space()='Continue']"
    val btnSaveAndContinue      = "//*[contains(@class,'govuk-button') and normalize-space()='Save and continue']"
    val btnConfirmAndContinue   = "//*[contains(@class,'govuk-button') and normalize-space()='Confirm and continue']"
    val btnConfirmAndSubmit     = "//*[contains(@class,'govuk-button') and normalize-space()='Confirm and submit']"
    val btnConfirmSubmit        = "//button[@type='submit' and contains(normalize-space(.), 'Confirm and submit')]"
    val btnAddPurchaser         = "//*[contains(@class,'govuk-button') and normalize-space()='Add a purchaser']"
    val btnConfirmAddress       = "continue"
    val lnkBack                 = "Back"
    val btnSubmit               = ".govuk-button"
    val lnkHeader               = ".govuk-header__link.govuk-header__service-name"
    val rdoYes                  = "#value"
    val rdoNo                   = "#value-2"
    val txtFileName             = ".govuk-body"
    val paragraphText           = By.ByClassName("govuk-body")
    val txtBannerTitle          = "#govuk-notification-banner-title"
    val lnkRemoveFile           = "dd[class='govuk-summary-list__actions'] a[class='govuk-link']"
    val txtPostCode: By         = By.ById("postcode")
    val txtAddress1: By         = By.ById("line1")
    val txtTown: By             = By.ById("town")
    val txtAddressPostCode      = By.ById("postcode")
    val lnkAddrManually         = "Enter the address manually"
    val cbxConfirm              = "#value_0"
    val txtFirstName: By        = By.ById("firstName")
    val txtLastName: By         = By.ById("lastName")
    val txtPreviousLastName: By = By.ById("previousLastName")
    val txtDoBDay: By           = By.id("dateOfBirth.day")
    val txtDoBMonth: By         = By.id("dateOfBirth.month")
    val txtDoBYear: By          = By.id("dateOfBirth.year")
    val txtEmailAddress: By     = By.ById("emailAddress")
    val txtPhoneNumber: By      = By.ById("phoneNumber")
    val txtCountry: By          = By.ById("countryCode")
    val txtPostalcode: By       = By.ById("postcode")
    val lnkmanualAddress        = "manualAddress"
    val txtAddressLine1: By     = By.ById("line1")
    val txtAddressLine2: By     = By.ById("line2")
    val txtAddressLine3: By     = By.ById("line3")
    val countryDropdown         = "#countryCode__listbox"
    val txtInput: By            = By.ById("value")
    val txtOtherReason: By      = By.ById("reason")
    val address1                = "#addressId"

    val lastNameChangeDate = DateLocators(
      By.id("lastNameChangeDate.day"),
      By.id("lastNameChangeDate.month"),
      By.id("lastNameChangeDate.year")
    )

    val moveAddressDate = DateLocators(
      By.id("moveAddressDate.day"),
      By.id("moveAddressDate.month"),
      By.id("moveAddressDate.year")
    )

    val dateUntaxedIncomeDirector = DateLocators(
      By.id("dateUntaxedIncomeDirector.day"),
      By.id("dateUntaxedIncomeDirector.month"),
      By.id("dateUntaxedIncomeDirector.year")
    )

    val dateLandPropertyUk = DateLocators(
      By.id("dateLandPropertyUk.day"),
      By.id("dateLandPropertyUk.month"),
      By.id("dateLandPropertyUk.year")
    )

    val dateTaxableForeignIncome = DateLocators(
      By.id("value.day"),
      By.id("value.month"),
      By.id("value.year")
    )

    val dateTrustSettlement = DateLocators(
      By.id("trustSettlementDate.day"),
      By.id("trustSettlementDate.month"),
      By.id("trustSettlementDate.year")
    )

    val dateAnnualIncome = DateLocators(
      By.id("value.day"),
      By.id("value.month"),
      By.id("value.year")
    )

    val dateUntaxedIncomePAYE = DateLocators(
      By.id("value.day"),
      By.id("value.month"),
      By.id("value.year")
    )

    val dateHighIncomeChildBenefit = DateLocators(
      By.id("value.day"),
      By.id("value.month"),
      By.id("value.year")
    )

    val dateCapitalGainsTax = DateLocators(
      By.id("value.day"),
      By.id("value.month"),
      By.id("value.year")
    )

    val dateOtherReason = DateLocators(
      By.id("reasonDate.day"),
      By.id("reasonDate.month"),
      By.id("reasonDate.year")
    )
  }

  def pageUrl: String

  def pageTitle: String

  /** Wait for visibility of an element */
  def waitForVisibilityOfElement(selector: By): WebElement =
    w.until(ExpectedConditions.visibilityOfElementLocated(selector))

  /** Generic input method */
  def input(selector: By, value: String): Unit = {
    val element = waitForVisibilityOfElement(selector)
    element.clear()
    element.sendKeys(value)
  }

  /** Method to input values into date, month and year fields */
  def inputDateMonthAndYear(
    dateSelector: By,
    monthSelector: By,
    yearSelector: By,
    dateValue: String,
    monthValue: String,
    yearValue: String
  ): Unit = {
    val dateElement  = waitForVisibilityOfElement(dateSelector)
    dateElement.clear()
    dateElement.sendKeys(dateValue)
    val monthElement = waitForVisibilityOfElement(monthSelector)
    monthElement.clear()
    monthElement.sendKeys(monthValue)
    val yearElement  = waitForVisibilityOfElement(yearSelector)
    yearElement.clear()
    yearElement.sendKeys(yearValue)
  }

  /** Generic click method */
  override def click(selector: By): Unit = {
    val element = waitForVisibilityOfElement(selector)
    element.click()
  }

  /** Generic clear method */
  def clear(selector: By): Unit = {
    val element = waitForVisibilityOfElement(selector)
    element.clear()
  }

  /** Specific actions */
  def clickSubmitButton(): Unit = click(By.cssSelector(Locators.btnSubmit))

  // def clickContinueButton(): Unit = click(By.xpath(Locators.btnContinue))

  def clickContinueButton(): Unit = click(By.cssSelector(Locators.btnContinue))

  def clickBackLink(): Unit = click(By.linkText(Locators.lnkBack))

  def saveAndContinue(): Unit = click(By.xpath(Locators.btnSaveAndContinue))

  def clickConfirmAddress(): Unit = click(By.id(Locators.btnConfirmAddress))

  def confirmAndContinue(): Unit = click(By.xpath(Locators.btnConfirmAndContinue))

  def confirmAndSubmit(): Unit = click(By.xpath(Locators.btnConfirmAndSubmit))

  def confirmSubmit(): Unit = click(By.xpath(Locators.btnConfirmSubmit))

  def clickAddPurchaser(): Unit = click(By.xpath(Locators.btnAddPurchaser))

  def header(): Unit = click(By.cssSelector(Locators.lnkHeader))

  def removeFile(): Unit = click(By.cssSelector(Locators.lnkRemoveFile))

  def clickCountryDropdown(): Unit = click(By.cssSelector(Locators.countryDropdown))

  /** Navigation methods */
  def navigateToPage(url: String): Unit = driver.navigate().to(url)

  def navigateBackToPage(): Unit = driver.navigate().back()

  /** Page validation methods */
  def isCurrentPage: Boolean = pageTitle.startsWith(getPageTitle)

  def isCurrentUrl: Boolean = getCurrentUrlInBrowser.contains(pageUrl)

  def getCurrentUrlInBrowser: String = driver.getCurrentUrl

  def getPageTitle: String = driver.getTitle

  /** Wait for page to load */
  def waitForPage(): Unit = fluentWait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("footer")))

  private def fluentWait: Wait[WebDriver] = new FluentWait[WebDriver](Driver.instance)
    .withTimeout(Duration.ofSeconds(30))
    .pollingEvery(Duration.ofMillis(500))
    .ignoring(classOf[NoSuchElementException])

  /** Radio button interaction */
  def radioButton(optionalValue: String): Unit = {
    val element: WebElement    = driver.findElement(By.cssSelector(optionalValue))
    val ex: JavascriptExecutor = driver.asInstanceOf[JavascriptExecutor]
    ex.executeScript("arguments[0].click()", element)
  }

  /** Checkbox interaction */
  def checkbox(optionalValue: String, shouldSelect: Boolean): Unit = {
    val element: WebElement    = driver.findElement(By.cssSelector(optionalValue))
    val ex: JavascriptExecutor = driver.asInstanceOf[JavascriptExecutor]
    val isChecked: Boolean     = element.isSelected
    if (shouldSelect && !isChecked) {
      ex.executeScript("arguments[0].click()", element)
    } else if (!shouldSelect && isChecked) {
      ex.executeScript("arguments[0].click()", element)
    }
  }

  def clickLinkById(linkId: String): Unit =
    try {
      click(By.id(linkId))
      println(s"Successfully clicked the link with ID: $linkId")
    } catch {
      case e: Exception =>
        println(s"Failed to click the link with ID: $linkId. Error: ${e.getMessage}")
    }

  def verifyPageTitle(expectedTitle: String): Unit = {
    waitForPageTitle(expectedTitle)
    assert(
      driver.getTitle == expectedTitle,
      s"Page title mismatch! Expected: $expectedTitle, Actual: ${driver.getTitle}"
    )
    println("Actual page title is: " + driver.getTitle)
  }

  def waitForPageTitle(expectedTitle: String): Unit =
    fluentWait.until(ExpectedConditions.titleContains(expectedTitle))

  case class DateLocators(
    day: By,
    month: By,
    year: By
  )

  def submitDate(locators: DateLocators): Unit = {

    val startDate = LocalDate.of(1906, 1, 3)
    val endDate   = LocalDate.now().minusYears(15).minusMonths(9)

    val daysBetween = ChronoUnit.DAYS.between(startDate, endDate)
    val randomDate  = startDate.plusDays(
      Random.nextLong(daysBetween + 1)
    )

    println(s"Random date: $randomDate")

    val dayElement = waitForVisibilityOfElement(locators.day)
    dayElement.clear()
    dayElement.sendKeys(randomDate.getDayOfMonth.toString)

    val monthElement = waitForVisibilityOfElement(locators.month)
    monthElement.clear()
    monthElement.sendKeys(randomDate.getMonthValue.toString)

    val yearElement = waitForVisibilityOfElement(locators.year)
    yearElement.clear()
    yearElement.sendKeys(randomDate.getYear.toString)
  }

  def submitDoB(): Unit = {

    val startDate = LocalDate.of(1906, 1, 1)
    val endDate   = LocalDate.now().minusYears(15).minusMonths(9)

    val daysBetween = ChronoUnit.DAYS.between(startDate, endDate)
    val randomDays  = Random.nextLong(daysBetween + 1)

    val randomDate = startDate.plusDays(randomDays)

    val day   = randomDate.getDayOfMonth.toString
    val month = randomDate.getMonthValue.toString
    val year  = randomDate.getYear.toString

    println(s"Random date: $day/$month/$year")

    val dayElement = waitForVisibilityOfElement(Locators.txtDoBDay)
    dayElement.clear()
    dayElement.sendKeys(day)

    val monthElement = waitForVisibilityOfElement(Locators.txtDoBMonth)
    monthElement.clear()
    monthElement.sendKeys(month)

    val yearElement = waitForVisibilityOfElement(Locators.txtDoBYear)
    yearElement.clear()
    yearElement.sendKeys(year)

  }
}
//
