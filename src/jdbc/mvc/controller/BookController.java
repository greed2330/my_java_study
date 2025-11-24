package jdbc.mvc.controller;

import jdbc.mvc.dto.BookDTO;
import jdbc.mvc.service.BookServiceImpl;
import jdbc.mvc.view.View;
/*
 * 작성일 : 2025.6.18
 * 작성자 : 임형욱
 * 설명 : 컨트롤러 - 고객의 요구사항(비즈니스 로직)에 대한 흐름제어를 담당합니다.
 * 			Book 정보에 대한 추가, 수정, 삭제, 도서아이디 조회, 전체목록 조회메뉴의 흐름 제어
 * 		BookController(프론트와 백엔드 연계작업) -> BookServiceImpl -> BookDAOImpl(DB)
 */
public class BookController {
	BookServiceImpl service = BookServiceImpl.getBsi();
	View view = new View();
	private static BookController Bct;
	
	public BookController(){}
	
	//싱글톤
	public static BookController getBct() {
		if(Bct == null) {
			Bct = new BookController();
		}
		return Bct;
	}
	
	// 1. 도서 추가
	public void bookAdd(BookDTO dto) {
		System.out.println("<<< BookController - bookInsert() >>>");
		System.out.println(dto);
		if(service.bookInsert(dto) == 0) {
			view.ErrorMsg("insert");
		}
		else{
			System.out.println("책 정보 추가 성공!!");
		}
	}
	
	// 2. 도서 정보 수정
	public void modifyBook(BookDTO dto) {
		System.out.println("<<< bookUpdate() >>>");
		if(service.bookUpdate(dto) == 0) {
			view.ErrorMsg("update");
		}
		else {
			System.out.println("책정보 수정 완료!!");
		}
	}
	
	// 3. 도서 정보 삭제
	public void bookDelete(int bookId) {
		System.out.println("<<< bookDelete() >>>");
		int deleteBook = service.bookDelete(bookId);
		if(deleteBook == 0) {
			view.ErrorMsg("delete");
		}
		else {
			System.out.printf("%d번 책 정보 삭제 완료\n", bookId);
		}
	}
	
	// 4. 도서 아이디로 조회
	public void selectBookID(int bookId) {
		System.out.println("<<< BookController-selectBookID() >>>");
		if(service.bookSearchID(bookId) != null) {
			view.bookSelect(service.bookSearchID(bookId));
		}
		else {
			view.ErrorMsg("select");
		}
	}
	
	// 5. 도서 제목으로 검색
	public void selectBookTitle(String title) {
		System.out.println("<<< BookController-selectBookTitle() >>>");
		view.bookSelect(service.bookSearchTitle(title));
	}
	
	// 6. 전체 목록 조회
	public void selectAllBook() {
		System.out.println("<<< BookController-selectAllBook() >>>");
		view.bookListAll(service.selectAllBook());
	}
}
