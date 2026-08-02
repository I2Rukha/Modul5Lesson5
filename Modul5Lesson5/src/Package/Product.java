package Package;

public class Product {
	
	private final String name;
	private double price;
	//Добавляем новый иммутабельный параметр
	private final String barCode;
	
	// Добавляем его в конструктор
	public Product(String name, String barCode) {
		
		this.name = name;
		this.barCode = barCode;
		
	}
	
	// Создаем СЕТТЕР для параметра "price"
	public void setPrice(double price) {
		
		this.price = price;
		
	}
	
	// Создаем ГЕТТЕР для нового параметра
	public String getBarCode() {
		
		return barCode;
		
	}
	
	public String getName() {
		
		return name;
		
	}
	
	public double getPrice() {
		
		return price;
		
	}
	
}