package de.sconto.pages;

import com.codeborne.selenide.Selenide;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class GoodsPage {

    public GoodsPage clickOnSofasCategory() {
        $x("//main[@id='mainContent']//a[@href='/sofas']").shouldBe(visible).click();
        return Selenide.page(this);
    }

    public GoodsPage clickOnTheFirstItem() {
        $("#mainContent article:nth-of-type(1) a[href^='/artikel/']").shouldBe(visible).click();
        return Selenide.page(this);
    }

    // 1) Додати в кошик
    public GoodsPage addItemToTheCart() {
        $("[data-testid='addToCartButton']").shouldBe(visible).click();
        return Selenide.page(this);
    }
}
