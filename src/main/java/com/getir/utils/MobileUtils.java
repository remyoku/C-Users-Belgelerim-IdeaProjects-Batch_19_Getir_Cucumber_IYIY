package com.getir.utils;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.appmanagement.ApplicationState;
import org.openqa.selenium.By;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static com.getir.utils.Driver.*;


public class MobileUtils implements Locators {

    public static AndroidDriver openApp(Device device, App app) {
        runAppiumService();
        return getDriver(device, app);
    }



    public static void closeApp(){
        getDriver().quit();
        stopAppiumService();
    }
    public static void closeAllApps(List<String> appPackages){
        for(String appPackage : appPackages){
            getDriver().terminateApp(appPackage);
        }
    }
    public static void clickWithText(String text){
        getDriver().findElement(By.xpath("//*[@text='"+text+"']")).click();
    }
    public  static By getLocatorByText(String text){
        return By.xpath("//*[@text='"+text+"']");
    }

    public static void swipeV(double startPoint, double endPoint ){
        int width = getDriver().manage().window().getSize().width;
        int height = getDriver().manage().window().getSize().height;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ofMillis(0),
                PointerInput.Origin.viewport(), width / 2, (int)(height * startPoint)));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));  //pressAction
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(600),
                PointerInput.Origin.viewport(), width / 2, (int)(height * endPoint)));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));   //releaseAction

        getDriver().perform(Arrays.asList(swipe));

    }
    public static void swipeUntil(By locator,double startPoint, double endPoint){
        //kaydırmaya devam et ve listin size ı 0 olana kadar devam et, 1 olduğu gibi durucak
        while (getDriver().findElements(locator).size()== 0){
            swipeV(startPoint,endPoint);
        }
    }
    public static void swipeAndClick(By locator,double startPoint, double endPoint){
        while (getDriver().findElements(locator).size()== 0){
            swipeV(startPoint,endPoint);
        }
        getDriver().findElement(locator).click();
    }

    public static void clickWithCoordinate(int x,int y){
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);
        tap.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, y));
        tap.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        tap.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

       getDriver().perform(Collections.singletonList(tap));
    }

    public static void activateBackgroundApp(String appPackage){
        ApplicationState applicationState= getDriver().queryAppState(appPackage);

        System.out.println("applicationState = " + applicationState);
        if(applicationState==ApplicationState.RUNNING_IN_BACKGROUND||
        applicationState == ApplicationState.RUNNING_IN_BACKGROUND_SUSPENDED){
            getDriver().activateApp(appPackage);
        }else {
            System.out.println("Uygulama zaten ön planda ya da geçersiz bir durumda !!!");
        }

        applicationState= getDriver().queryAppState(appPackage);
        System.out.println("applicationState = " + applicationState);

    }
    public static void waitBy(int second){
        try {
            Thread.sleep(second*1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
