package Package;

// Создаем иммутабельный класс согласно заданию
public class Book {
	
	// Создаем параметры для нашего класса
	private final String name;
	private final String author;
	private final int pagesCount;
	private final String ISBN;
	
	// Создаем конструктор для нашего класса
	public Book(String name, String author, int pagesCount, String ISBN) {
		
		this.name = name;
		this.author = author;
		this.pagesCount = pagesCount;
		this.ISBN = ISBN;
		
	}
	
	// Создаем ГЕТТЕРы для наших параметров
	public String getName() {
		
		return name;
		
	}
	
	public String getAuthor() {
		
		return author;
		
	}
	
	public int getPagesCount() {
		
		return pagesCount;
		
	}
	
	public String getISBN() {
		
		return ISBN;
		
	}

}