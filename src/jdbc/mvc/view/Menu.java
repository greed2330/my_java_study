package jdbc.mvc.view;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;

import jdbc.mvc.controller.BoardController;
import jdbc.mvc.controller.BookController;
import jdbc.mvc.controller.PhoneController;
import jdbc.mvc.dto.BoardDTO;
import jdbc.mvc.dto.BookDTO;
import jdbc.mvc.dto.PhoneDTO;

/*
 * 작성일 : 2025.06.18
 * 작성자 : 임형욱
 */
public class Menu {
	
	//입출력 위한 스캐너
	Scanner sc = new Scanner(System.in);
	BookController bc = BookController.getBct();
	BoardController bct = new BoardController();
	PhoneController pct = new PhoneController(); 
	private BookDTO bookdto = new BookDTO();
	private BoardDTO boarddto = BoardDTO.getBoardDTO();
	private PhoneDTO pdto = PhoneDTO.getDto();
	
	private static Menu menu;
	
	public static Menu getMenu() {
		if(menu == null){
			menu = new Menu();
		}
		return menu;
	}
	
	// 1.도서관리	2. 게시판	3. 개인취향의 주제 4. 종료
	public void displayMenu() {
		while(true) {
			System.out.println("*--------------------------------------------*");
			System.out.println("	1.도서관리 2. 게시판관리 3. 전화번호부관리 4. 종료");
			System.out.println("*--------------------------------------------*");
			System.out.print("▶ 메뉴선택 : ");
			int menuNo = sc.nextInt();
			sc.nextLine();
			switch(menuNo) {
			case 1 : 
				book_menu();
				break;
			case 2 :
				board_menu();
				break;
			case 3 : 
				phone_menu();
				break;
			case 4 :
				System.out.println("프로그램을 종료합니다.");
				System.out.println();
				return;
			default : 
				System.out.println("메뉴를 다시 선택해 주세요.");
			}//switch
		}//while
	}
	
	//----------------------------------------------
	// 1. 도서관리 메뉴
	public void book_menu() {
		System.out.println("<<book_menu>>");
		System.out.println("*-------------------------------------------------------------------*");
		System.out.println(" 1.추가 2.수정 3.삭제 4.도서아이디로 조회 5.도서제목 조회 6.전체목록 조회	7.종료	");
		System.out.println("*-------------------------------------------------------------------*");
		System.out.print("▶ 메뉴선택 : ");
		int BookmenuNo = sc.nextInt();
		sc.nextLine();
		switch(BookmenuNo) {
			case 1 : 
				bc.bookAdd(bookInput());
				break;
			case 2 :
				bc.modifyBook(bookUpdate());
				break;
			case 3 :
				bc.bookDelete(bookId());
				break;
			case 4 :
				bc.selectBookID(bookId());
				break;
			case 5 :
				bc.selectBookTitle(bookTitle());
				break;
			case 6 :
				bc.selectAllBook();
				break;
			case 7 :
				System.out.println("도서관리 프로그램을 종료합니다.");
				System.out.println();
				return;
			default : 
				System.out.println("메뉴를 다시 선택해 주세요.");
		}//switch
	}
	
	// 1-1. book 추가
	public BookDTO bookInput() {
		//콘솔에서 입력한 값 -> setter로 BookDTO 멤버변수 전달
		System.out.println("정보 입력");
		try {
			System.out.print("도서명 : ");
			bookdto.setTitle(sc.nextLine());
			
			System.out.print("\n저자 : ");
			bookdto.setAuthor(sc.nextLine());
			
			System.out.print("\n출판사 : ");
			bookdto.setPublisher(sc.nextLine());
			
			System.out.print("\n가격 : ");
			bookdto.setPrice(sc.nextInt());
		}
		catch (InputMismatchException e) {
			System.out.println("정보를 잘못 입력하였습니다.");
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return bookdto; //book ~~~
	}
	
	//책내옹 수정
	public BookDTO bookUpdate() {
		try {
			System.out.print("정보를 수정할 도서 id :");
			bookdto.setBookId(sc.nextInt());
			sc.nextLine();
			System.out.printf("<<<%d번 도서 수정>>>\n", bookdto.getBookId());
			bookInput();
		} 
		catch (InputMismatchException e) {
		System.out.println("정보를 잘못 입력하였습니다.");
		}
		catch (Exception e) {
		e.printStackTrace();
		}
		return bookdto;
	}
	
	//책 ID로 조회
	public int bookId() {
		System.out.print("도서ID 입력 :");
		return Integer.parseInt(sc.nextLine());
	}
	
	//책 제목으로 조회
	public String bookTitle() {
		System.out.print("도서명 입력 :");
		return sc.nextLine();
	}
	
	//----------------------------------------------
	// 2. 게시판 메뉴
	public void board_menu() {
		System.out.println("<<board_menu>>");
		System.out.println("*-------------------------------------------------------------------*");
		System.out.println(" 1.추가 2.수정 3.삭제 4.글번호로 조회 5.제목으로 조회 6.전체목록 조회 7.종료 ");
		System.out.println("*-------------------------------------------------------------------*");
		System.out.print("▶ 메뉴선택 : ");
		int boardmenuNo = sc.nextInt();
		sc.nextLine();
		switch (boardmenuNo) {
		case 1:
			bct.boardAdd(insertboard());
			break;
		case 2:
			bct.boardUpdate(updateBoard());
			break;
		case 3:
			bct.boardDelete(boardNo());
			break;
		case 4:
			bct.searchBoardNo(boardNo());
			break;
		case 5:
			bct.searchBoardTitle(boardTitle());
			break;
		case 6:
			bct.selectAllBoard();
		case 7:
			System.out.println("게시판 프로그램을 종료합니다.");
			System.out.println();
			return;
		default:
			System.out.println("메뉴를 다시 선택해 주세요.");
		}
	}
	
	//검색
	public int boardNo() {
		System.out.print("게시판 번호 입력 : ");
		return Integer.parseInt(sc.nextLine());
	}
	
	public String boardTitle() {
		System.out.print("게시판 제목 입력 : ");
		return sc.nextLine();
	}
	
	public BoardDTO updateBoard() {
		System.out.println("수정할 글 번호를 입력해주세요.");
		boarddto.setBoardNo(Integer.parseInt(sc.nextLine()));
		insertboard();
		return boarddto;
	}
	
	public BoardDTO insertboard() {
		try {
			System.out.print("글제목 : ");
			boarddto.setBoardTitle(sc.nextLine());
			
			System.out.print("글내용 : ");
			boarddto.setBoardContent(sc.nextLine());
			
			System.out.print("작성자 : ");
			boarddto.setBoardId(sc.nextLine());
		}
		catch (InputMismatchException e) {
			e.printStackTrace();
		}
		return boarddto;
	}
	
	//----------------------------------------------
	//3. jdbc_mvc 메뉴(개인)
	public void phone_menu() {
		System.out.println("<< phone_menu() >>");
		System.out.println("*-------------------------------------------------------------------*");
		System.out.println(" 1.추가 2.수정 3.삭제 4.번호로 조회 5.전화번호으로 조회 6.전체목록 조회 7.종료 ");
		System.out.println("*-------------------------------------------------------------------*");
		System.out.print("▶ 메뉴선택 : ");
		int phonemenuNo = sc.nextInt();
		sc.nextLine();
		switch (phonemenuNo){
		case 1:
			pct.insertPhone(insertPhone());
			break;
		case 2:
			pct.updatePhone(updatePhone());
			break;
		case 3:
			System.out.print("삭제할 ");
			pct.deletePhone(userNo());
			break;
		case 4:
			pct.selectUserNo(userNo());
			break;
		case 5:
			pct.selectPhoneNo(PhoneNo());
			break;
		case 6:
			pct.selectAllPhone();
			break;
		case 7:
			System.out.println("전화번호부 프로그램을 종료합니다.");
			System.out.println();
			return;
		default:
			System.out.println("메뉴를 다시 선택해 주세요.");
		}
	}
	
	public int userNo() {
		System.out.print("사용자 번호 입력 : ");
		return Integer.parseInt(sc.nextLine());
	}
	
	public int PhoneNo() {
		System.out.print("공백, -없이 전화번호 입력 : ");
		return Integer.parseInt(sc.nextLine());
	}
	
	public PhoneDTO updatePhone() {
		System.out.println("수정할 연락처 번호를 입력해주세요.");
		pdto.setUserNo(Integer.parseInt(sc.nextLine()));
		insertPhone();
		return pdto;
	}
	
	public PhoneDTO insertPhone() {
		try {
			System.out.print("공백, -없이 전화번호 입력 : ");
			pdto.setPhoneNo(sc.nextLine());
			
			System.out.print("이름 : ");
			pdto.setName(sc.nextLine());
			
			System.out.print("별명 : ");
			pdto.setUserID(sc.nextLine());
		}
		catch (InputMismatchException e) {
			e.printStackTrace();
		}
		return pdto;
	}
	
}//class Menu
