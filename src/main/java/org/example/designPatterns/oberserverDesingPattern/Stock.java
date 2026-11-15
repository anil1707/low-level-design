package org.example.designPatterns.oberserverDesingPattern;

import org.example.designPatterns.oberserverDesingPattern.obserable.AndroidObservable;
import org.example.designPatterns.oberserverDesingPattern.obserable.IphoneObservable;
import org.example.designPatterns.oberserverDesingPattern.obserable.StockObservable;
import org.example.designPatterns.oberserverDesingPattern.observer.EmailNotificationObserver;
import org.example.designPatterns.oberserverDesingPattern.observer.NotificationObserver;
import org.example.designPatterns.oberserverDesingPattern.observer.TextNotificationObserver;

public class Stock {
    public static void main(String[] args) {
        NotificationObserver obs1 = new TextNotificationObserver();
        NotificationObserver obs2 = new TextNotificationObserver();
        NotificationObserver obs3 = new EmailNotificationObserver();

        StockObservable iphoneObservable = new IphoneObservable();
        StockObservable androidObservable = new AndroidObservable();

        iphoneObservable.subscribe(obs1);
        androidObservable.subscribe(obs2);
        iphoneObservable.subscribe(obs3);

        iphoneObservable.notifySubs();
        androidObservable.notifySubs();


    }
}
