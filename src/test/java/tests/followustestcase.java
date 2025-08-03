package tests;

import io.cucumber.java.Before;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.assertionpageregisteration;
import pages.homepage;
import pages.registerpage;

public class followustestcase {

    ChromeDriver driver;
    homepage home;
    registerpage reg;
    assertionpageregisteration assertpage;

    @Before
    public void user_is_on_homepage() {
        driver = new ChromeDriver();
        driver.get("https://demo.nopcommerce.com/");
        home = new homepage(driver);
        reg = new registerpage(driver);
        assertpage = new assertionpageregisteration(driver);
    }



    @When("The user clicks on the Facebook icon")
    public void theUserClicksOnTheFacebookIcon() {
        home.clickonfacebookicon();
    }


    @Then("A new tab should open with URL {string}")
    public void aNewfacebookTabShouldOpenWithURL(String arg0) {
        home.directtofollowpages("https://www.facebook.com/nopCommerce");
    }


    @When("The user clicks on the Twitter icon")
    public void theUserClicksOnTheTwitterIcon() {
        home.clickontwittericon();
    }

    @Then("user should see {string}")
    public void aNewtwitterTabShouldOpenWithURL(String arg0) {
        home.directtofollowpages("https://x.com/nopCommerce");
    }

@When("The user clicks on the YouTube icon")
    public void userclickonyoutubeicon(){
    home.clickonyoutubeicon();
}

    @Then("he will be redirected to {string}")
    public void aNewyoutubeTabShouldOpenWithURL(String arg0) {
        home.directtofollowpages("https://www.youtube.com/user/nopCommerce");
    }

    @When("The user clicks on the RSS icon")
    public void theUserClicksOnTheRSSIcon() {
        home.clickonrssicon();
    }

    @Then("the user should see {string}")
    public void aNewrssTabShouldOpenWithURL(String arg0) {
        home.directtofollowpages("https://demo.nopcommerce.com/new-online-store-is-open");
    }



}
