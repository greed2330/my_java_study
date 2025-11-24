package jdbc.mvc.controller;

import jdbc.mvc.dto.BoardDTO;
import jdbc.mvc.service.BoardServiceImpl;
import jdbc.mvc.view.View;

public class BoardController {
	BoardServiceImpl service = new BoardServiceImpl();
	View view = new View();
	
	public void boardAdd(BoardDTO dto) {
		System.out.println("<<<BoardController - boardAdd()>>>");
		if(service.boardInsert(dto) == 0) {
			view.ErrorMsg("insert");
		}
		else {
			System.out.println("게시판 추가 완료");
		}
	}
	
	public void boardUpdate(BoardDTO dto) {
		System.out.println("<<<BoardController - boardUpdate()>>>");
		if(service.boardUpdate(dto) == 0) {
			view.ErrorMsg("update");
			
		}
		else {
			System.out.println("게시판 수정 완료");
		}
	}
	
	public void boardDelete(int boardNo) {
		System.out.println("<<<BoardController - boardDelete()>>>");
		System.out.println(boardNo+"번 게시판을 삭제합니다");
		if(service.boardDelete(boardNo) == 0){
			view.ErrorMsg("delete");
		}
		else {
			System.out.println("게시판 삭제 완료");
		}
	}
	
	public void searchBoardNo(int boardNo) {
		System.out.println("<<<BoardController - searchBoardNo>>>");
		if(service.searchBoardNo(boardNo) != null) {
			view.boardSelect(service.searchBoardNo(boardNo));
		}
		else {
			view.ErrorMsg("select");
		}
	}
	
	public void searchBoardTitle(String boardTitle) {
		System.out.println("<<<BoardController - selectAllBoard()>>>");
		if(service.searchBoardTitle(boardTitle) != null) {
			view.boardSelect(service.searchBoardTitle(boardTitle));
		}
		
	}
	
	public void selectAllBoard() {
		System.out.println("<<<BoardController - selectAllBoard()>>>");
		if(service.searchAllBoard() != null) {
			view.boardListAll(service.searchAllBoard());
		}
		else {
			view.ErrorMsg("select");
		}
	}
}
