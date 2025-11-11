package com.getir.pages;

import com.getir.utils.MobileUtils;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import static com.getir.utils.MobileUtils.*;


public class HomePage extends BasePage{

    @FindBy(id = "com.getir.casestudy.dev:id/ga_toolbar_getirLogoImageView")
    public WebElement homePageGetirTitle;

    @FindBy(xpath = "//*[@text='Dondurma']")
    public WebElement dondurmaCategory;

    @FindBy(id = "com.getir.casestudy.dev:id/ga_toolbar_getir10GABasketButton")
    public WebElement basketBtn;

    @FindBy(id="tvTitle")
    public List<WebElement> homePageMenuItems;


    public Set<String> getHomePageMenuItemNames(){
        Set<String> set = new LinkedHashSet<>();

        for (WebElement element  : homePageMenuItems ) {
        		set.add(element.getText());
        		}
        swipeUntil(getLocatorByText("Bebek"),.8,.3);

        for (WebElement element  : homePageMenuItems ) {
            set.add(element.getText());
        }
        System.out.println("set = " + set);

        return set;
    }
    public int getNumberOfMenuItems(){
        return getHomePageMenuItemNames().size();
    }

}
