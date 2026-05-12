package pages;

import annotations.Path;
import annotations.Template;
import annotations.UrlTemplates;
import jakarta.inject.Inject;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

@Path("/")
@UrlTemplates(
        @Template("/article/$1")
)
public class MainPage extends AbsBasePage<MainPage> {

    public MainPage(WebDriver driver) {
        super(driver);
    }

    @Inject
    private ArticlePage articlePage;

    @FindBy(css = "[data-qa='NewsMainList_first'] [data-qa='Text']")
    private WebElement newsPictureTitle;

    @FindBy(css = "[data-qa='NewsMainList_first'] a")
    private WebElement newsPictureLink;

    public String getNewsPictureTitle() {
        return newsPictureTitle.getText();
    }

    public ArticlePage clickArticleLink() {
        newsPictureTitle.click();

        return articlePage;
    }

}
