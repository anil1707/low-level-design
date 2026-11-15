package org.example.designPatterns.oberserverDesingPattern.observer;

import org.example.designPatterns.oberserverDesingPattern.obserable.StockObservable;

public class EmailNotificationObserver implements NotificationObserver{

    public StockObservable stockObservable;

    @Override
    public void update(){
        System.out.println("Email: stock available now");
    }
}
