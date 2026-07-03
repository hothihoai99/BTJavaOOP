package Bai3.common;

public class Basetest {
    public void createDriver(){
        System.out.println(Constants.browser);
        System.out.println(Constants.headless);
        System.out.println(Constants.report);


    }
    public void closeDriver( ){
        System.out.println("Closed browser" + Constants.browser);
    }

}
