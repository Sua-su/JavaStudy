package test;

import test.teset1;

public class test32 extends teset1{
	
	private String author;
	private String description;
	private String category;
	private String releaseDate;
	
	public test32(String bookId, String name, int unitPirce) {
		super(bookId ,name, unitPirce);
	}

	public test32(String bookId, String name, int unitPirce, String author,
		String description, String category, String releaseDate) {
		super(bookId, name, unitPirce);
		this.author = author;
		this.description = description;
		this.category= category;
		this.releaseDate = releaseDate;
	
	}
}

