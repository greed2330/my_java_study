package jdbc.mvc.service;

import java.util.List;

import jdbc.mvc.dto.BoardDTO;

public interface BoardService {
	//게시판 추가
	public int boardInsert(BoardDTO dto);
	
	//게시판 정보수정
	public int boardUpdate(BoardDTO dto);
	
	//게시판 삭제
	public int boardDelete(int boardId);
	
	//게시판 아이디로 검색
	public BoardDTO searchBoardNo(int boardNo);
	
	//게시판 제목으로 검색
	public BoardDTO searchBoardTitle(String boardtitle);
	
	// 6. 전체 목록 조회
	public List<BoardDTO> searchAllBoard();
}
