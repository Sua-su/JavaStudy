package test;


public abstract class teset1 {
	String bookId;
	String name;
	int unitPrice;
	
	public teset1(String bookId, String name, int unitPrice) {
		this.bookId = bookId;
		this.name = name;
		this.unitPrice = unitPrice;
	}
	
	abstract String getBookId();
	
	abstract String getName();
	
	abstract int getUnitprice();
	
	abstract void setBookId(String bookId);
	
	abstract void setName(String name);
	
	abstract void setUnutPrice(int unitPrice);

}
