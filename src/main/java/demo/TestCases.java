package demo;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("start-maximized");
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-gpu");
        options.addArguments("--disable-background-networking");

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() throws InterruptedException {
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.makemytrip.com/");

String urlString = driver.getCurrentUrl();

if (urlString.contains("makemytrip")) {
    System.out.println("Test case passed");
} else {
    System.out.println("Test case failed");
}
        System.out.println("end Test case: testCase01");
    }

    public void testCase02() throws InterruptedException {
        System.out.println("Start Test case: testCase02");
        driver.get("https://www.makemytrip.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        
        try {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-cy='closeModal']")))
                .click();
    } catch (TimeoutException e) {
        // Popup did not appear
    }

    wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-cy='fromCity']")));
        WebElement fromCityInput = driver.findElement(By.xpath("//input[@data-cy='fromCity']"));
        fromCityInput.click();

        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("blr");
        List<WebElement> options = driver.findElements(By.xpath("//li[@role='option']"));
        for (WebElement option : options) {
            if (option.getText().contains("Bengaluru, India")) {
                option.click();
                break;
            }
        }

        
        WebElement toCityInput = driver.findElement(By.xpath("//input[@data-cy='toCity']"));
        toCityInput.click();

        driver.findElement(By.xpath("//input[@placeholder='To']")).sendKeys("del");
        List<WebElement> options2 = driver.findElements(By.xpath("//li[@role='option']"));
        for (WebElement option : options2) {
            if (option.getText().contains("New Delhi, India")) {
                option.click();
                break;
            }
        }

    List<WebElement> dates = driver.findElements(
    By.xpath("//div[@class='DayPicker-Day']")
);

boolean dateSelected = false;

for (WebElement date : dates) {
    String dateText = date.getText().trim();
    String ariaLabel = date.getAttribute("aria-label");

    if (dateText.trim().startsWith("29") && "Fri Jan 29 2027".equals(ariaLabel)) {
        date.click();
        dateSelected = true;
        break;
    }
}

if (!dateSelected) {
    throw new RuntimeException("January 29, 2027 date not found");
}

wait.until(ExpectedConditions.invisibilityOfElementLocated(
    By.xpath("//div[contains(@class,'DayPicker')]")
));

        WebElement searchButton = wait.until(
    ExpectedConditions.elementToBeClickable(
        By.xpath("//button[text()='Search']")
    )
);
searchButton.click();

        List<WebElement> flightResults = wait.until(
    ExpectedConditions.presenceOfAllElementsLocatedBy(
        By.xpath("//span[@class='fareBlock__fareValue']")
    )
);

List<String> flightPrices = new ArrayList<>();

for (WebElement flight : flightResults) {
    String perAdultPrice = flight.getText();
    flightPrices.add(perAdultPrice);
}

System.out.println("Flight Prices: " + flightPrices);

        System.out.println("end Test case: testCase02");
    }

    public void testCase03() throws InterruptedException {
        System.out.println("Start Test case: testCase03");
        driver.get("https://www.makemytrip.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

         try {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-cy='closeModal']")))
                .click();
    } catch (TimeoutException e) {
        // Popup did not appear
    }

        driver.findElement(By.xpath("//li[@data-cy='menu_Trains']//span[text()='Trains'][1]")).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@data-cy='fromCity']")));
        WebElement fromCityInput = driver.findElement(By.xpath("//input[@data-cy='fromCity']"));
        fromCityInput.click();

    

        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("ypr");
        List<WebElement> options = driver.findElements(By.xpath("//li[@role='option']"));
        for (WebElement option : options) {
            if (option.getText().contains("YPR")) {
                option.click();
                break;
            }
        }
        
        WebElement toCityInput = driver.findElement(By.xpath("//span[@data-cy='toCityLabel']"));
        toCityInput.click();

        driver.findElement(By.xpath("//input[@title='To']")).sendKeys("ndls");
        List<WebElement> options2 = driver.findElements(By.xpath("//li[@role='option']"));
        for (WebElement option : options2) {
            if (option.getText().contains("NDLS")) {
                option.click();
                break;
            }
        }

        WebElement travelDate = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@data-cy='departure' and @id='travelDate'] | //span[@data-cy='travelDatelabel']")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", travelDate);

        List<WebElement> dates = driver.findElements(
    By.xpath("//div[@class='DayPicker-Day']")
);

for (WebElement date : dates) {

    String dateText = date.getText();

    if (dateText.equals("29") &&
        date.getAttribute("aria-label").contains("Fri Jan 29 2027")) {

        date.click();
        break;
    }
}

        driver.findElement(By.xpath("//span[@data-cy='class']")).click();

        List<WebElement> classes = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//ul[@class='travelForPopup']/li")));

        for (WebElement option : classes) {
            if (option.getText().contains("Third AC")) {
                option.click();
                break;
            }
        }
        wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//a[normalize-space()='Search']"))).click();

        List<WebElement> prices = driver.findElements(By.xpath("//p[@data-testid='class-info' and text()='3A']/../following-sibling::p"));

        List<String> priceList = new ArrayList<>();

        for (WebElement price : prices) {
            priceList.add(price.getText().replaceAll("[^0-9]", ""));
        }

        List<WebElement> prices2 = driver.findElements(By.xpath("//p[contains(@class,'SeatChangeSegment_segmentClassText') and text()='3A']/following-sibling::p"));

        for (WebElement price : prices2) {
            priceList.add(price.getText().replaceAll("[^0-9]", ""));
        }
        System.out.println("Train Price: " + priceList);
        System.out.println("end Test case: testCase03");
        }

    public void testCase04() throws InterruptedException{
        System.out.println("Start Test case: testCase04");
        driver.get("https://www.makemytrip.com/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

         try {
        new WebDriverWait(driver, Duration.ofSeconds(3))
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-cy='closeModal']")))
                .click();
    } catch (TimeoutException e) {
        // Popup did not appear
    }

        driver.findElement(By.xpath("//li[@data-cy='menu_Buses']//span[text()='Buses'][1]")).click();

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[@data-cy='fromCity']")));
        WebElement fromCityInput = driver.findElement(By.xpath("//span[@data-cy='fromCity']"));
        fromCityInput.click();

    

        driver.findElement(By.xpath("//input[@placeholder='From']")).sendKeys("bangl");

        wait.until(ExpectedConditions.elementToBeClickable(
        By.xpath("//li[@role='option' and contains(.,'Bengaluru')][1]"))).click();
        


        WebElement to = wait.until(ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//input[@title='To']")));

        to.sendKeys("kathma");

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("(//li[@role='option' and contains(.,'Kathmandu')])[1]"))).click();


        WebElement travelDate = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//input[@id='travelDate']")));
        ((org.openqa.selenium.JavascriptExecutor) driver).executeScript("arguments[0].click();", travelDate);

  List<WebElement> dates = wait.until(
    ExpectedConditions.visibilityOfAllElementsLocatedBy(
        By.xpath("//div[@class='DayPicker-Day']")
    )
);

for (WebElement date : dates) {
    System.out.println(
        "Date: " + date.getText() +
        " | Aria: " + date.getAttribute("aria-label")
    );
}

for (WebElement date : dates) {

    String dateText = date.getText();

    if (dateText.equals("29") &&
        date.getAttribute("aria-label").contains("Fri Jan 29 2027")) {

        date.click();
        break;
    }
}

        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='search_button']"))).click();

       String notFoundMsg = wait.until(
    ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//div[contains(@class,'mainHeading')]")
    )
).getText();

System.out.println("Bus message: " + notFoundMsg);

if (notFoundMsg.trim().equals("No buses found for 29th of next Month")) {
    System.out.println("Test case passed: No buses found message is displayed");
} else {
    System.out.println("Test case failed: No buses found message is not displayed");
}

                System.out.println("end Test case: testCase04");
            }

}
