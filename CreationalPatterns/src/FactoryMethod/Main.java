package FactoryMethod;

public class Main {

	public static void main(String[] args) {

		NotificationFactory factory;
		
		factory = new EmailNotificationFactory();
		factory.notifyUser("selam");
		
		factory = new SmsNotificationFactory();
		factory.notifyUser("Kod: 1234");

	}

}
