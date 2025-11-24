package jdbc.mvc.service;
import java.util.List;

import jdbc.mvc.dto.BookDTO;

public interface BookService {
	
	//도서 추가
	public int bookInsert(BookDTO dto);	//1이면 성공, 0는 실패
	
	// 2. 도서 정보 수정
	public int bookUpdate(BookDTO dto);
	
	// 3. 도서 정보 삭제
	public int bookDelete(int bookId);
	
	// 4. 도서 아이디로 검색
	public BookDTO bookSearchID(int bookId);
	
	// 5. 도서 제목으로 검색
	public BookDTO bookSearchTitle(String title);
	
	// 6. 전체 목록 조회
	public List<BookDTO> selectAllBook();
}
