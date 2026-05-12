package pages;

import annotations.Path;
import annotations.Template;
import annotations.UrlTemplates;
import commons.AbsCommon;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public abstract class AbsBasePage<T> extends AbsCommon {

    private String baseUrl = System.getProperty("base.url");

    public AbsBasePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(tagName = "h1")
    private WebElement header;

    private String getPath() {
        Class<T> clazz = (Class<T>) getClass();
        if (clazz.isAnnotationPresent(Path.class)) {
            Path path = clazz.getDeclaredAnnotation(Path.class);
            return path.value();
        }

        return "";
    }

    private String getPathByTemplate(String... data) {
        Class<T> clazz = (Class<T>) getClass();
        if (clazz.isAnnotationPresent(UrlTemplates.class)) {
            UrlTemplates urlTemplates = clazz.getDeclaredAnnotation(UrlTemplates.class);
            Template template = urlTemplates.value();

            String templateStr = template.value();

            for (int i = 0; i < data.length; i++) {
                templateStr = templateStr.replace("$" + i + 1, data[i]);
            }

            return templateStr;
        }
        return "";
    }

    public T pageHeaderShouldBeSameAs(String expectedHeader) {
        Assertions.assertEquals(expectedHeader, header.getText());
        return (T) this;
    }

    public T open() {
        driver.get(baseUrl + getPath());
        return (T) this;
    }

    public T open(String... data) {
        String url = getPath().isEmpty() ? baseUrl + getPathByTemplate(data) : baseUrl + getPath() + getPathByTemplate(data);

        driver.get(url);

        return (T) this;
    }
}
