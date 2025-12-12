package Prototype;

import java.util.ArrayList;
import java.util.List;

public class Main {

	
	public static void main(String[] args) {
		
		List <String> basePages = new ArrayList<>();
		basePages.add("Giris");
		basePages.add("Kullanım kosullari");
		
		Document template = new Document ("Standart sozlemes", basePages);
		
		
		//1. kullanıcı
		
		Document customerA = template.copy();
		customerA.setTitle("Musteri A - Sozlesme");
		customerA.addPage("Musteri A - Ek maddeler");
		
		
		//2. kullanıcı
		
		Document customerB = template.copy();
		customerB.setTitle("Muster B - sozlesme");
		customerB.addPage("musteri B - ek maddeler");
		
		System.out.println("Template: " + template);
		System.out.println("customer A: " + customerA);
		System.out.println("customer B: " + customerB);
	
	
	}
}
