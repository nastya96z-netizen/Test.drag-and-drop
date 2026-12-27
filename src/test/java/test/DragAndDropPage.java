package test;

import com.codeborne.selenide.DragAndDropOptions;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebElementCondition;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.DragAndDropOptions.DragAndDropMethod.ACTIONS;
import static com.codeborne.selenide.DragAndDropOptions.to;

public class DragAndDropPage {

    SelenideElement draggable = $("#draggable");
    SelenideElement droppable = $("#droppable");

    private final SelenideElement demoFrame = $(".demo-frame");

    public void switchToDemoFrame() {
        switchTo().frame(demoFrame);
    }

    public void checkDraggable(){
        draggable.shouldBe(visible);
    }

    public void checkDroppable(){
        droppable.shouldBe(visible);
    }

    public void dragAndDrop() {
        actions().dragAndDrop(draggable, droppable).perform();
    }

    public void checkDroppedState() {
        droppable.shouldHave(cssClass("ui-state-highlight"));
        droppable.$("p").shouldHave(text("Dropped!"));
    }

}
