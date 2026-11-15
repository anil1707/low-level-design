package org.example.designPatterns.oberserverDesingPattern.obserable;

import org.example.designPatterns.oberserverDesingPattern.observer.NotificationObserver;

import java.util.ArrayList;
import java.util.List;

public class AndroidObservable implements StockObservable {

    List<NotificationObserver> androidObservableList = new ArrayList<>();
    int stock = 0;


    @Override
    public void subscribe(NotificationObserver observer) {
        androidObservableList.add(observer);
    }

    @Override
    public void unsubscribe(NotificationObserver observer) {
        androidObservableList.remove(observer);
    }

    @Override
    public void notifySubs() {

        if(stock == 0){
           for(NotificationObserver observer : androidObservableList){
               observer.update();
           }
           setData(20);
        }

    }

    @Override
    public void setData(int stock) {
        this.stock = stock;
        notifySubs();
    }


}
