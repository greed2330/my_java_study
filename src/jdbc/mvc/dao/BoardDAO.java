package jdbc.mvc.dao;

import java.util.List;

import jdbc.mvc.dto.BoardDTO;

public interface BoardDAO {
	//1. 게시판 추가	(성공은 1, 실패는 0)
	public int boardInsert(BoardDTO dto);
	// 2. 게시판 정보 수정
	public int boardUpdate(BoardDTO dto);
	// 3. 게시판 삭제
	public int boardDelete(int boardNo);
	// 4. 게시판 아이디 조회
	public BoardDTO selectBoardID(int boardNo);
	// 5. 도서 제목으로 조회
	public BoardDTO selectBoardTitle(String boardTitle);
	// 6. 전체 목록 조회
	public List<BoardDTO> selectAllBoard();
	
}
