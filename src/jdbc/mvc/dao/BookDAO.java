package jdbc.mvc.dao;

import java.util.List;

import jdbc.mvc.dto.BookDTO;

public interface BookDAO {
	// 1. 도서 추가	(성공은 1, 실패는 0)
	public int bookInsert(BookDTO dto);
	// 2. 도서 정보 수정
	public int bookUpdate(BookDTO dto);
	// 3. 도서 정보 삭제
	public int bookDelete(int bookId);
	// 4. 도서 아이디 조회
	public BookDTO selectBookID(int bookId);
	// 5. 도서 제목으로 조회
	public BookDTO selectBookTitle(String Title);
	// 6. 전체 목록 조회
	public List<BookDTO> selectAllBook();
}
