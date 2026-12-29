package in.ayush;

import in.ayush.notification.EmailService;
import in.ayush.notification.NotificationService;
import in.ayush.notification.PopUpNotificationService;

public class OrderService {
    NotificationService notification;
    public OrderService(NotificationService notification)
    {
        this.notification= notification;
    }
    public void placeOrder(){
        System.out.println("Order placed");
        notification.sendNotification();
    }
}
