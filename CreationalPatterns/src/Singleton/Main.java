package Singleton;

public class Main {

	public static void main(String[] args) {

		Logger logger1 = Logger.getInstance();
		Logger logger2 = Logger.getInstance();
		
		logger1.log("Uygulama başladı");
		logger2.log("Devam");
		
		System.out.println(logger1 == logger2);
		
		
	}

}
