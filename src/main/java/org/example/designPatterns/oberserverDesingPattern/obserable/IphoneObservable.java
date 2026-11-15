package org.example.designPatterns.oberserverDesingPattern.obserable;

import org.example.designPatterns.oberserverDesingPattern.observer.NotificationObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneObservable implements StockObservable{
    int stock = 0;

    List<NotificationObserver> iPhoneObserver = new ArrayList<>();
    @Override
    public void subscribe(NotificationObserver observer) {
        iPhoneObserver.add(observer);
    }

    @Override
    public void unsubscribe(NotificationObserver observer) {
        iPhoneObserver.remove(observer);
    }

    @Override
    public void notifySubs() {
        if(stock == 0){
            for (NotificationObserver observer : iPhoneObserver){
                observer.update();
            }
            setData(20);
        }
    }

    @Override
    public void setData(int stock) {
        this.stock = stock;
    }
}
