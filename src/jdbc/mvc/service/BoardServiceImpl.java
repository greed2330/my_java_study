package jdbc.mvc.service;

import java.util.List;

import jdbc.mvc.dao.BoardDAOImpl;
import jdbc.mvc.dto.BoardDTO;

public class BoardServiceImpl implements BoardService{
	private BoardDAOImpl dao = new BoardDAOImpl();
	
	@Override
	public int boardInsert(BoardDTO dto) {
		return dao.boardInsert(dto);
	}

	@Override
	public int boardUpdate(BoardDTO dto) {
		return dao.boardUpdate(dto);
	}

	@Override
	public int boardDelete(int boardId) {
		return dao.boardDelete(boardId);
	}

	@Override
	public BoardDTO searchBoardNo(int boardNo) {
		return dao.selectBoardID(boardNo);
	}

	@Override
	public BoardDTO searchBoardTitle(String boardtitle) {
		return dao.selectBoardTitle(boardtitle);
	}

	@Override
	public List<BoardDTO> searchAllBoard() {
		return dao.selectAllBoard();
	}

}
