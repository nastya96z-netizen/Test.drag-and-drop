package test;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.switchTo;

public class ModalDialogPage {
    private final SelenideElement animationTab = $(byText("Animation"));
    private final SelenideElement demoFrame = $(".demo-frame");
    private final SelenideElement openDialogButton = $("#opener");
    private final SelenideElement dialogWindow = $(".ui-dialog");
    private final SelenideElement dialogTitle = $(".ui-dialog-title");
    private final SelenideElement dialogContent = $("#dialog");
    private final SelenideElement closeButton = $(".ui-dialog-titlebar-close");

    public void openAnimationExample() {
        animationTab.click();
        switchTo().frame(demoFrame);
    }

    public void checkDialogHidden() {
        dialogWindow.shouldNotBe(visible);
    }

    public void openDialog() {
        openDialogButton.shouldBe(visible).click();
        dialogWindow.shouldBe(visible);
    }

    public void checkDialogContent(String expectedTitle, String expectedText) {
        dialogTitle.shouldHave(text(expectedTitle));
        dialogContent.shouldHave(text(expectedText));
    }

    public void closeDialog() {
        closeButton.shouldBe(visible).click();
        dialogWindow.shouldBe(disappear);
    }
}
