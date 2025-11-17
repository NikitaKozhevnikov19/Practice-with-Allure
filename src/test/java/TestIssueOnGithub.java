import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selectors.withText;
import static com.codeborne.selenide.Selenide.*;
import static io.qameta.allure.Allure.step;


public class TestIssueOnGithub {

    private static final String REPOSITORY = "NikitaKozhevnikov19/Practice-with-Allure";
    private static final String BUG_TYPE = "invalid"; // изменили на новую метку

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        Configuration.pageLoadStrategy = "eager";
    }

    @BeforeEach
    public void setUp() {
        SelenideLogger.addListener("allureListener", new AllureSelenide());
    }

    @AfterEach
    public void tearDown() {
        SelenideLogger.removeListener("allureListener");
    }

    @Test
    @Owner("NikitaKozhevnikov19")
    @DisplayName("Проверка Issue в репозитории github")
    @Link(value = "GitHub Issue", url = "https://github.com/NikitaKozhevnikov19/Practice-with-Allure/issues")
    @Severity(SeverityLevel.CRITICAL)
    @Feature("Issue в репозитории")
    @Story("Создание и проверка Issue")
    void testSelenideWithListener() {
        open("https://github.com/" + REPOSITORY);
        $("#issues-tab [data-content='Issues']").click();
        $(withText("#2")).shouldBe(Condition.exist);
        $("a[href='/NikitaKozhevnikov19/Practice-with-Allure/issues/2']")
                .shouldHave(Condition.exactText("FirstIssue"));
        $$(".prc-Text-Text-0ima0").findBy(Condition.text(BUG_TYPE)).shouldBe(Condition.visible);
    }


    @Test
    @Owner("NikitaKozhevnikov19")
    @DisplayName("Проверка Issue в репозитории github")
    @Link(value = "GitHub Issue", url = "https://github.com/NikitaKozhevnikov19/Practice-with-Allure/issues")
    @Severity(SeverityLevel.CRITICAL)
    @Feature("Issue в репозитории")
    @Story("Создание и проверка Issue")
    void lambdaTestAllure() {
        step("Открываем репозиторий GitHub", () ->
                open("https://github.com/" + REPOSITORY)
        );
        step("Кликаем по вкладке Issues", () ->
                $("#issues-tab [data-content='Issues']").click()
        );
        step("Проверяем название Issue #2", () ->
                $("a[href='/NikitaKozhevnikov19/Practice-with-Allure/issues/2']")
                        .shouldHave(Condition.exactText("FirstIssue"))
        );
        step("Проверяем тип ошибки " + BUG_TYPE, () ->
                $$(".prc-Text-Text-0ima0").findBy(Condition.text(BUG_TYPE))
                        .shouldBe(Condition.visible)
        );
    }


    @Test
    @Owner("NikitaKozhevnikov19")
    @DisplayName("Проверка Issue в репозитории github")
    @Link(value = "GitHub Issue", url = "https://github.com/NikitaKozhevnikov19/Practice-with-Allure/issues")
    @Severity(SeverityLevel.CRITICAL)
    @Feature("Issue в репозитории")
    @Story("Создание и проверка Issue")
    void testAllureWithSteps() {
        open("https://github.com/" + REPOSITORY);
        AllureSteps allureSteps = new AllureSteps();
        allureSteps.takeScreenshot("После открытия репозитория");
        allureSteps.clickIssuesTab();
        allureSteps.checkIssueTitle();
        allureSteps.checkLabel(BUG_TYPE);
        allureSteps.takeScreenshot("После проверки типа ошибки");
    }


}
