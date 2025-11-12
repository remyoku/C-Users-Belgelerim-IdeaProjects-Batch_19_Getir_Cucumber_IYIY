package com.getir.pages;

import com.getir.utils.MobileUtils;
import org.openqa.selenium.By;

import static com.getir.utils.MobileUtils.*;

public class ProductPage extends BasePage {

    public void addProductToBasket(String productName){
        swipeAndClick(By.xpath("//*[@text='"+productName+"']/..//*[@resource-id='com.getir.casestudy.dev:id/btnAdd']"),.6,.3);

    }
}
