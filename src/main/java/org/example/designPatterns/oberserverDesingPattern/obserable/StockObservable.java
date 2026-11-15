package org.example.designPatterns.oberserverDesingPattern.obserable;

import org.example.designPatterns.oberserverDesingPattern.observer.NotificationObserver;

public interface StockObservable {

    public void subscribe(NotificationObserver observer);

    public void unsubscribe(NotificationObserver observer);

    public void notifySubs();

    public void setData(int stock);
}
