package AbstractFactory;

public class DarkCheckbox implements Checkbox{

	@Override
	public void render() {
		System.out.println("Light checkbox is rendered");
	}
}
