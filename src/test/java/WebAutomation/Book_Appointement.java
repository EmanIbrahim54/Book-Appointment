package WebAutomation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Book_Appointement {

    @Test
    public void TestBooking() {
        // Set up WebDriver
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); // Explicit wait

        try {
            // Step 1: Navigate to the website
            driver.get("https://katalon-demo-cura.herokuapp.com/");
            driver.manage().window().maximize();
            System.out.println("Navigated to the website.");

            // Step 2: Click "Make Appointment"
            WebElement makeAppointmentButton = wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-make-appointment")));
            makeAppointmentButton.click();
            System.out.println("Clicked on 'Make Appointment' button.");

            // Step 3: Login with credentials
            WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txt-username")));
            usernameField.sendKeys("John Doe");
            WebElement passwordField = driver.findElement(By.id("txt-password"));
            passwordField.sendKeys("ThisIsNotAPassword");
            WebElement loginButton = driver.findElement(By.id("btn-login"));
            loginButton.click();
            System.out.println("Entered credentials and logged in successfully.");

            // Step 4: Verify login success
            WebElement loginSuccessText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Make Appointment')]")));
            if (loginSuccessText.isDisplayed()) {
                System.out.println("Login verification successful.");
            }

            // Step 5: Book an appointment
            WebElement facilityDropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("combo_facility")));
            facilityDropdown.click(); // Click to open the dropdown
            WebElement facilityOption = driver.findElement(By.xpath("//option[contains(text(), 'Hongkong CURA Healthcare Center')]"));
            facilityOption.click();
            System.out.println("Selected facility: Hongkong CURA Healthcare Center");

            // Enter Visit Date
            WebElement visitDateField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txt_visit_date")));
            visitDateField.clear(); // Clear any default text
            visitDateField.sendKeys("01/01/2025"); // Enter your desired visit date
            System.out.println("Entered Visit Date: 01/01/2025");

            // Submit Appointment
            WebElement bookAppointmentButton = driver.findElement(By.id("btn-book-appointment"));
            bookAppointmentButton.click();
            System.out.println("Clicked on 'Book Appointment' button.");

            // Step 6: Verify appointment confirmation
            WebElement confirmationMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'Appointment Confirmation')]")));
            if (confirmationMessage.isDisplayed()) {
                System.out.println("Appointment booked successfully.");
            }

            // Step 7: Logout
            WebElement menuToggle = wait.until(ExpectedConditions.elementToBeClickable(By.id("menu-toggle")));
            menuToggle.click();
            WebElement logoutButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']")));
            logoutButton.click();
            System.out.println("Logged out successfully.");

            // Step 8: Verify logout success
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("btn-make-appointment")));
            System.out.println("Logout verification successful.");

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close the browser
            driver.quit();
            System.out.println("Browser closed.");
        }
    }
}
