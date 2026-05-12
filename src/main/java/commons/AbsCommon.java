package commons;

import com.google.inject.Guice;
import modules.PagesModule;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;

public abstract class AbsCommon {

    protected WebDriver driver;
    protected Actions actions;

    public AbsCommon(WebDriver driver) {
        this.driver = driver;

        Guice.createInjector(new PagesModule(driver)).injectMembers(this);

        this.actions = new Actions(driver);

        PageFactory.initElements(driver, this);
    }
}