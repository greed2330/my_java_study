package jdbc.mvc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jdbc.mvc.dto.BoardDTO;

public class BoardDAOImpl implements BoardDAO {
	private static BoardDAOImpl boardDAO;
	BoardDTO dto = BoardDTO.getBoardDTO();
	//DB연결
	Connection conn = null;			//오라클 연결
	PreparedStatement pstmt = null;	//SQL 문장
	ResultSet rs = null;			//SQL 실행 결과 받기.
	
				  //jdbc:DB유형:jdbc thin드라이버:호스트:포트번호:DB이름
	String dbUrl = "jdbc:oracle:thin:@localhost:1521/xe";
	String dbID = "scott_05";
	String dbPassword = "tiger";	
	
	public static BoardDAOImpl getBoardDAO() {
		return boardDAO;
	}
	
	
	@Override
	public int boardInsert(BoardDTO dto) {
		System.out.println("BoardDAOImpl - boardInsert()");
		System.out.println(dto.getBoardId());
		int insertCnt = 0;
		String query = """
				INSERT INTO mvc_board_tbl(boardNo, boardTitle, boardContent, boardId)
				VALUES((SELECT NVL(MAX(boardNo)+1, 1) FROM mvc_board_tbl), ?, ?, ?)
				""";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, dto.getBoardTitle());
			pstmt.setString(2, dto.getBoardContent());
			pstmt.setString(3, dto.getBoardId());
			insertCnt = pstmt.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return insertCnt;
	}

	@Override
	public int boardUpdate(BoardDTO dto) {
		System.out.println("BoardDAOImpl - boardUpdate");
		System.out.println(dto.getBoardId());
		int updateCnt = 0;
		String query = """
				UPDATE mvc_board_tbl
				SET boardTitle = ?, boardContent = ?, boardId = ?
				WHERE boardNo = ?
				""";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, dto.getBoardTitle());
			pstmt.setString(2, dto.getBoardContent());
			pstmt.setString(3, dto.getBoardId());
			pstmt.setInt(4, dto.getBoardNo());
			updateCnt = pstmt.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		return updateCnt;
	}

	@Override
	public int boardDelete(int boardNo) {
		System.out.println("BoardDAOImpl - boardDelete()");
		String query = """
				DELETE FROM mvc_board_tbl WHERE boardNo = ?
				""";
		int deleteCnt = 0;
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, boardNo);
			deleteCnt = pstmt.executeUpdate();
		}
		catch (SQLException e) {
			e.printStackTrace();
			return 0;
		}
		finally {
			try {
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
			}
			catch(SQLException e){
			e.printStackTrace();
			}
		}
		return deleteCnt;
	}

	@Override
	public BoardDTO selectBoardID(int boardNo) {
		String query = "SELECT boardNo, boardTitle, boardContent, boardId, boardRegDate"
				+ " FROM mvc_board_tbl WHERE boardNo = ? ORDER BY boardNo";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, boardNo);
			
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				dto.setBoardNo(rs.getInt("boardNo"));
				dto.setBoardTitle(rs.getString("boardTitle"));
				dto.setBoardContent(rs.getString("boardContent"));
				dto.setBoardId(rs.getString("boardId"));
				dto.setBoardRegDate(rs.getString("boardRegDate"));
			}
		} 
		catch (SQLException e) {
			e.printStackTrace();
			return null;
		}finally {
			try {
				if(rs != null)rs.close();
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
				return null;
			}
		}
		return dto;
	}

	@Override
	public BoardDTO selectBoardTitle(String boardTitle) {
		String query = "SELECT * FROM mvc_board_tbl WHERE boardTitle = ? ORDER BY boardNo";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, boardTitle);
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				dto.setBoardNo(rs.getInt("boardNo"));
				dto.setBoardTitle(rs.getString("boardTitle"));
				dto.setBoardContent(rs.getString("boardContent"));
				dto.setBoardId(rs.getString("boardId"));
				dto.setBoardRegDate(rs.getString("boardRegDate"));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			return null;
		}finally {
			try {
				if(rs != null)rs.close();
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
				return null;
			} 
		}
		return dto;
	}

	@Override
	public List<BoardDTO> selectAllBoard() {
		List<BoardDTO> dtoList = new ArrayList<BoardDTO>();
		String query = "SELECT * FROM mvc_board_tbl ORDER BY boardNo";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			
			System.out.println("//////전체 게시판목록을 조회합니다//////");
			while(rs.next()) {
				BoardDTO dto = new BoardDTO();
				dto.setBoardNo(rs.getInt("boardNo"));
				dto.setBoardTitle(rs.getString("boardTitle"));
				dto.setBoardContent(rs.getString("boardContent"));
				dto.setBoardId(rs.getString("boardId"));
				dto.setBoardRegDate(rs.getString("boardRegDate"));
				dtoList.add(dto);
			}
		} catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		finally {
			try {
				if(rs != null) rs.close();
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
			}
			catch (Exception e) {
				e.printStackTrace();
			}
		}
		return dtoList;
	}

}
