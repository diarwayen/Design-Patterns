package Prototype;

import java.util.ArrayList;
import java.util.List;

public class Document {

		
	private String title;
	private List<String> pages;
	
	public Document(String title, List<String> pages) {
		
		this.title = title;
		this.pages = pages;
	}
	
	public void setTitle(String title) {
		this.title = title;
	}
	
	public void addPage(String page) {
		this.pages.add(page);
	}
	
	
	public Document copy() {
		return new Document(this.title, new ArrayList<>(this.pages));
	}
	
	@Override
	
	public String toString() {
        return "Document{" +
                "title='" + title + '\'' +
                ", pages=" + pages +
                '}';
	}
}
