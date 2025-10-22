package ro.emanuel.lidl.pojo;

public class Lidl {
	
	private int id;
	private String productName;
	private String section;
	private int price;
	
	public Lidl(int id, String productName, String section, int price) {
		super();
		this.id = id;
		this.productName = productName;
		this.section = section;
		this.price = price;
	}

	public Lidl(String productName, String section, int price) {
		this.productName = productName;
		this.section = section;
		this.price = price;
	}

	public Lidl() {
		super();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setName(String name) {
		this.productName = name;
	}

	public String getSection() {
		return section;
	}

	public void setSection(String section) {
		this.section = section;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}


}
