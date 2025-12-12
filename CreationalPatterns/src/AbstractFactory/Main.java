package AbstractFactory;

public class Main {

	public static void main(String[] args) {
		
		UIFactory factory;
		
		factory = new LightUIFactory();
		runUI(factory);
		
		factory = new DarkUIFactory();
		runUI(factory);
	}

	private static void runUI(UIFactory factory) {

		Button button = factory.createButton();
		Checkbox checkbox = factory.createCheckbox();
		
		button.render();
		checkbox.render();
	}
}
