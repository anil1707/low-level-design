package org.example.designPatterns.oberserverDesingPattern.observer;

import org.example.designPatterns.oberserverDesingPattern.obserable.StockObservable;

public class TextNotificationObserver implements NotificationObserver{
    @Override
    public void update(){
        System.out.println("Text: stock available now");
    }
}
