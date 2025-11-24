package jdbc.mvc.view;

import java.util.Iterator;
import java.util.List;

import jdbc.mvc.dto.BoardDTO;
import jdbc.mvc.dto.BookDTO;
import jdbc.mvc.dto.PhoneDTO;

/*
 * 뷰 - 결과 확면
 * 		Book, 또는 Board 정보 출력, 에러메시지, 결과 조회
 */
public class View {
	private static View view;
	
	public View() {}
	
	public static View getView(){
		if(view == null) {
			view = new View();
		}
		return view;
	}
	
	public void ErrorMsg(String msg) {
		switch(msg) {
		case "insert" : 
			System.out.println("데이터 추가 실패!!");
			break;
		case "update" :
			System.out.println("데이터 수정 실패!!");
			break;
		case "delete" :
			System.out.println("데이터 삭제 실패!!");
			break;
		case "select" :
			System.out.println("데이터 조회 실패!!");
			break;
		default : 
			System.out.println("에러!!");
		}
	}
	
	//전체 도서목록
	public void bookListAll(List<BookDTO> dtoArr) {
		// 방법1. 향상된 for문 조회
		//	for(BookDTO dto : dtoArr) {
		//		bookSelect(dto);
		//	}
		// 방법2. Iterator 조회
		Iterator<BookDTO> iterdto = dtoArr.iterator();
		try {
			while(iterdto.hasNext()) {
				bookSelect(iterdto.next());
			}
			Thread.sleep(2000);	//출력된 상태로 2초간 화면 멈춰두기
		} 
		catch (InterruptedException e) {
			System.err.println("err - BookView bookListAll()");
			e.printStackTrace();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void bookSelect(BookDTO dto) {
		System.out.print("도서ID : "+dto.getBookId()+" | ");
		System.out.print("타이틀 : "+dto.getTitle()+" | ");
		System.out.print("저자 : "+dto.getAuthor()+" | ");
		System.out.print("출판사 : "+dto.getPublisher()+" | ");
		System.out.print("가격 : "+dto.getPrice()+"\n");
	}
	
	public void boardListAll(List<BoardDTO> dtoArr) {
		Iterator<BoardDTO> iterdto = dtoArr.iterator();
		try {
			while(iterdto.hasNext()) {
				boardSelect(iterdto.next());
			}
			Thread.sleep(2000);	//출력된 상태로 2초간 화면 멈춰두기
		}
		catch (InterruptedException e) {
			System.err.println("err - BookView bookListAll()");
			e.printStackTrace();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void boardSelect(BoardDTO dto) {
		System.out.print("글번호 : "+ dto.getBoardNo()+" | ");
		System.out.print("타이틀 : "+ dto.getBoardTitle()+" | ");
		System.out.print("콘텐츠 : "+ dto.getBoardContent()+" | ");
		System.out.print("작성자 Id : "+ dto.getBoardId()+" | ");
		System.out.print("작성일자 : "+ dto.getBoardRegDate()+"\n");
	}
	
	public void PhoneListAll(List<PhoneDTO> list) {
		Iterator<PhoneDTO> iterDto = list.iterator();
		try {
			while(iterDto.hasNext()) {
				PhoneSelect(iterDto.next());
			}
			Thread.sleep(2000);	//출력된 상태로 2초간 화면 멈춰두기
		}
		catch (InterruptedException e) {
			System.err.println("err - BookView bookListAll()");
			e.printStackTrace();
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void PhoneSelect(PhoneDTO dto){
		System.out.println("사용자 번호 : "+dto.getUserNo());
		System.out.println("사용자 이름 : "+dto.getName());
		System.out.println("폰번호 : "+dto.getPhoneNo());
		System.out.println("별칭 : "+dto.getUserID());
	}
}
