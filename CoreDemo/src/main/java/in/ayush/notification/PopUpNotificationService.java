package in.ayush.notification;

public class PopUpNotificationService implements NotificationService{

    @Override
    public void sendNotification()
    {
        System.out.println("PopUpNotification sent");
    }
}
