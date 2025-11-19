import com.codeborne.selenide.Condition;
import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import static com.codeborne.selenide.Selenide.*;

public class AllureSteps {

    private final SelenideElement issuesTab = $("#issues-tab [data-content='Issues']");
    private final SelenideElement checkName = $("a[href='/NikitaKozhevnikov19/Practice-with-Allure/issues/2']");
    private final String expectedTitle = "FirstIssue";
    private final ElementsCollection labelCollection = elements(".prc-Text-Text-0ima0");

    @Step("Открываем репозиторий {repoUrl}")
    public void openRepository(String repoUrl) {
        open(repoUrl);
    }

    @Step("Кликаем по вкладке Issues")
    public void clickIssuesTab() {
        issuesTab.click();
    }

    @Step("Проверяем название Issue")
    public void checkIssueTitle() {
        checkName.shouldHave(Condition.exactText(expectedTitle));
    }

    @Step("Проверяем тип ошибки {bugType}")
    public void checkLabel(String bugType) {
        labelCollection.findBy(Condition.text(bugType))
                .shouldBe(Condition.visible);
    }


    // Скриншот страницы для Allure отчёта

    @Attachment(value = "{name}", type = "image/png", fileExtension = "png")
    public byte[] takeScreenshot(String name) {
        return ((TakesScreenshot) WebDriverRunner.getWebDriver())
                .getScreenshotAs(OutputType.BYTES);
    }
}
