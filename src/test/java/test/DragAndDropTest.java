package test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;


public class DragAndDropTest {
    DragAndDropPage dragAndDropPage = new DragAndDropPage();

    @Test
    public void dragAndDropTest(){
        Configuration.pageLoadStrategy = "eager";
        open("https://jqueryui.com/droppable/");
            dragAndDropPage.switchToDemoFrame();
            dragAndDropPage.checkDraggable();
            dragAndDropPage.checkDroppable();
            dragAndDropPage.dragAndDrop();
            dragAndDropPage.checkDroppedState();

        }
    }

