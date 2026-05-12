import extensions.UIExtension;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import pages.MainPage;

@ExtendWith(UIExtension.class)
public class MainPageTest {

    @Inject
    private MainPage mainPage;

    @Test
    public void clickNewsLink(){
        String title = mainPage.open().
                getNewsPictureTitle();

        mainPage.clickArticleLink().
                pageHeaderShouldBeSameAs(title);
    }

}
