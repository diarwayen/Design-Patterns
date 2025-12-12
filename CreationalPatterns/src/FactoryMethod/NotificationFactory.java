package FactoryMethod;

public abstract class NotificationFactory {

	
	public abstract Notification createNotification();
	
	public void notifyUser (String message) {
		Notification notification = createNotification();
		notification.send(message);
	}
}
