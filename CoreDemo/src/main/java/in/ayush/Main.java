package in.ayush;

import in.ayush.notification.EmailService;
import in.ayush.notification.NotificationService;
import in.ayush.notification.PopUpNotificationService;
import in.ayush.notification.SmsService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        NotificationService notification = new PopUpNotificationService();

        OrderService order = new OrderService(notification);
        order.placeOrder();
}
}