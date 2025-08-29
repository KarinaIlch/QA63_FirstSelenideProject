package de.sconto.pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;

public class CartPage {

    // 1) поле PLZ → клік "In den Warenkorb" у першій модалці
    // 2) одразу клік "Zum Warenkorb" у другій модалці
    public CartPage enterZipCode() {
        $("[data-testid='overlayContent']").should(appear)
                .$("#zipCode").setValue("42477");
        $("[data-testid='overlayContent']").$(byText("In den Warenkorb")).click();
        $("[data-testid='overlayContent']").$(byText("Zum Warenkorb")).click();

        return this; // вже на сторінці кошика
    }

    public CartPage verifyTheItem(String title, String article) {
        $("#mainContent").shouldHave(
                text(title),
                text("Artikelnr.: " + article));
        return this;
    }

}


