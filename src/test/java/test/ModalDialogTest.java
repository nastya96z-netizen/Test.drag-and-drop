package test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.open;

public class ModalDialogTest {

    ModalDialogPage dialogPage = new ModalDialogPage();

    @BeforeEach
    public void setUp() {
        Configuration.pageLoadStrategy = "eager";
        open("https://jqueryui.com/dialog/");
    }

    @Test
    public void testDialogOpenContentAndClose() {
        dialogPage.openAnimationExample();
        dialogPage.checkDialogHidden();
        dialogPage.openDialog();
        dialogPage.checkDialogContent(
                "Basic dialog",
                "This is an animated dialog which is useful for displaying information.");
        dialogPage.closeDialog();
    }
}
