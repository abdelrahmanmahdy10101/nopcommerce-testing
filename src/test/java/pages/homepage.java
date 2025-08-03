package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.Color;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.testng.AssertJUnit.assertTrue;

public class homepage {
    ChromeDriver drive;

    WebDriverWait wait; // Add this global WebDriverWait variable

    private By reglink = By.className("ico-register");
    private By loginlink = By.linkText("Log in");
    private By currencyDropdown = By.id("customerCurrency");
    private By productPrices = By.cssSelector(".price.actual-price");
    private By wishlistvar=By.cssSelector("img[alt='Picture of HTC smartphone']");
    private By divbarvar=By.cssSelector("div.bar-notification.success");
    private By greenmsgvar=By.linkText("wishlist");
    private By slidervar=By.className("slider-img");
    public homepage(ChromeDriver d){
        this.drive=d;
        this.wait = new WebDriverWait(d, Duration.ofSeconds(10)); // Initialize wait in constructor

    }
    public void navigatetoreg(){
        drive.findElement(reglink).click();
    }
    public void navtologinpage() {
        drive.findElement(loginlink).click();
    }


    public void the_user_selects_from_the_currency_dropdown(String currency) {
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(currencyDropdown));
        Select select = new Select(dropdown);
        select.selectByVisibleText(currency);

        // Wait for page refresh after currency change
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void the_euro_symbol_should_be_displayed_for_all_product_prices(String symbol) {
        // Wait for prices to load with Euro symbol
        wait.until(ExpectedConditions.presenceOfElementLocated(productPrices));

        List<WebElement> prices = drive.findElements(productPrices);

        if (prices.isEmpty()) {
            throw new AssertionError("No product prices found on the page");
        }

        for (WebElement price : prices) {
            String priceText = price.getText();
            System.out.println("Price found: " + priceText);

            if (!priceText.contains(symbol)) {
                throw new AssertionError("Euro symbol " + symbol + " not found in price: " + priceText);
            }
        }

        System.out.println("All " + prices.size() + " product prices contain the Euro symbol: " + symbol);
    }



public void useraddwhitlist(){
    drive.findElement(wishlistvar).findElement(By.xpath("..")).click();

}
     public void appearmessage() {
         SoftAssert softAssert = new SoftAssert();

         try {
             WebDriverWait wait = new WebDriverWait(drive, Duration.ofSeconds(10));

             // 1. Wait and click the "Add to wishlist" button
             WebElement wishlistBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id("add-to-wishlist-button-18")));
             wishlistBtn.click();

             // 2. Wait for the green message bar to appear
             WebElement messageBar = wait.until(ExpectedConditions.presenceOfElementLocated(
                     divbarvar));

             // 3. Wait for the text to be present
             wait.until(ExpectedConditions.textToBePresentInElement(messageBar, "The product has been added to your wishlist"));

             // 4. Assert message is displayed
             softAssert.assertTrue(messageBar.isDisplayed(), "❌ Success message not displayed.");

             // 5. Assert message content
             String actualMessage = messageBar.getText().trim();
             softAssert.assertTrue(actualMessage.contains("The product has been added to your wishlist"),
                     "❌ Message text mismatch. Got: " + actualMessage);

             // 6. Get background-color in RGBA format
             String rgbaColor = messageBar.getCssValue("background-color");
             System.out.println("🎨 Background color (RGBA): " + rgbaColor);

             // 7. Convert RGBA to HEX
             String hexColor = Color.fromString(rgbaColor).asHex();
             System.out.println("🎨 Converted to HEX: " + hexColor);

             // 8. Compare to expected HEX color
             String expectedHexColor = "#4bb07a";
             softAssert.assertEquals(hexColor, expectedHexColor, "❌ Background color does not match expected green.");

         } catch (Exception e) {
             System.out.println("⚠️ Exception during appearmessage(): " + e.getMessage());
             e.printStackTrace();
             softAssert.fail("❌ Test failed due to exception: " + e.getMessage());
         }

         // 9. Finalize soft assertions
         softAssert.assertAll();
     }


     public void click_on_whitlist_in_green_message(){
         drive.findElement(greenmsgvar);
     }


     public void theItemQuantityInTheWishlistShouldBeGreaterThan(int minExpectedQuantity) {
         WebDriverWait wait = new WebDriverWait(drive, Duration.ofSeconds(10));

         // Wait until the wishlist quantity is visible
         WebElement wishlistQtyElement = wait.until(ExpectedConditions.visibilityOfElementLocated(
                 By.cssSelector("span.wishlist-qty")
         ));

         // Get the text and extract the number from "(1)"
         String qtyText = wishlistQtyElement.getText(); // e.g., "(1)"
         int actualQty = Integer.parseInt(qtyText.replaceAll("[^0-9]", ""));

         // Assert the quantity is greater than the minimum
         assertTrue("Wishlist quantity should be greater than " + minExpectedQuantity, actualQty > minExpectedQuantity);
     }

     public void clickbanner(){
         WebElement slider = drive.findElement(By.className("slider-img"));

     }

     public void navigattonotexistnokiapage(String expectedurl){
         String expectedUrl = "https://demo.nopcommerce.com/nokia-lumia-1020";

         WebDriverWait wait = new WebDriverWait(drive, Duration.ofSeconds(10));
         wait.until(ExpectedConditions.urlContains("nokia-lumia")); // wait for navigation attempt

         String actualUrl = drive.getCurrentUrl();

         // Hard assertion to ensure it's a bug if we don't land on the correct page
         Assert.assertEquals("UI Bug: URL did not change after clicking slider", expectedUrl, actualUrl);
     }

    public void navigattonotexistiphonepage(String expectedurl){
        String expectedUrl = "https://demo.nopcommerce.com/iphone-6";

        WebDriverWait wait = new WebDriverWait(drive, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("iphone-6")); // wait for navigation attempt

        String actualUrl = drive.getCurrentUrl();

        // Hard assertion to ensure it's a bug if we don't land on the correct page
        Assert.assertEquals("UI Bug: URL did not change after clicking slider", expectedUrl, actualUrl);
    }







public void clickonfacebookicon(){
    WebElement facebookLink = drive.findElement(By.cssSelector("a[href='https://www.facebook.com/nopCommerce']"));
    facebookLink.click();
}

public void directtofollowpages(String expectedurl) {
    // Switch to new tab
    ArrayList<String> tabs = new ArrayList<>(drive.getWindowHandles());
    drive.switchTo().window(tabs.get(1));

    String actualUrl = drive.getCurrentUrl();
    Assert.assertEquals(actualUrl, expectedurl);

}
    public void clickontwittericon(){
        WebElement twitter = drive.findElement(By.cssSelector("a[href='https://twitter.com/nopCommerce']")
        );
        twitter.click();
    }


    public void clickonyoutubeicon(){
        WebElement youtube = drive.findElement(By.cssSelector("a[href='https://www.youtube.com/user/nopCommerce']"));
        youtube.click();
    }
    public void clickonrssicon(){
        WebElement rss = drive.findElement(By.cssSelector("a[href='https://demo.nopcommerce.com/news/rss/1']"));
        rss.click();
    }


}