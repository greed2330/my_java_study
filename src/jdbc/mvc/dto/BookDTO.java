package jdbc.mvc.dto;


//DTO(데이터 전송 객체 : Data Transfer Object) => DB테이블 : 멤버변수 : 화면 input 박스
public class BookDTO {
	
	// 멤버변수 = 컬럼명
	private int bookId;		//도서번호(기본 키 PK)	//int = NUM
	private String title;	//도서명				//String = vacharto
	private String author;	//저자
	private String publisher;	//출판사
	private int price;		//가격
	private String pubdate;	//출판일
	
	// 생성자
	public BookDTO() {
	}
	
	public BookDTO(int bookId, String title, String author, String publisher, int price, String pubdate) {
		this.bookId = bookId;
		this.title = title;
		this.author = author;
		this.publisher = publisher;
		this.price = price;
		this.pubdate = pubdate;
	}


	// 멤버메서드
	public int getBookId() {
		return bookId;
	}

	public void setBookId(int bookId) {
		this.bookId = bookId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAuthor() {
		return author;
	}

	public void setAuthor(String author) {
		this.author = author;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public String getPubdate() {
		return pubdate;
	}

	public void setPubdate(String pubdate) {
		this.pubdate = pubdate;
	}
	
	//toString
	@Override
	public String toString() {
		return "BookDTO [title=" + title + ", author=" + author + ", publisher=" + publisher
				+ ", price=" + price + ", pubdate=" + pubdate + "]";
	}
	
}
