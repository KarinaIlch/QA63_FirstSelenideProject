package de.sconto.stepDefinitions;

import de.sconto.pages.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static com.codeborne.selenide.Selenide.page;

public class SelectGoodsSteps {

    @When("User selects Mobel category")
    public void select_Mobel_category() {
        page(HomePage.class).clickOnMobelCategory();

    }

    @And("User select Sofas category")
    public void select_Sofas_category() {
        page(GoodsPage.class).clickOnSofasCategory();
    }

    @And("User select the first item from the list")
    public void select_the_first_item_from_the_list() {
        page(GoodsPage.class).clickOnTheFirstItem();
    }

    @And("User adds the item to the cart")
    public void add_the_item_to_the_cart() {
        page(GoodsPage.class).addItemToTheCart();
    }

    @And("User enterZipCode")
    public void enterZipCode() {
        page(CartPage.class).enterZipCode();
    }

    @Then("User verifies the item in the Cart")
    public void verifies_the_item() {
        page(CartPage.class).verifyTheItem("Ecksofa Carla", "50408542");
    }
}


