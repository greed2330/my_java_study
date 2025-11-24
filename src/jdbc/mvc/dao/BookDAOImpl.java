package jdbc.mvc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jdbc.mvc.dto.BookDTO;


//DAO - DB 처리(DB 연결, 데이터 CRUD)
public class BookDAOImpl implements BookDAO{
	//DB 연결	 --
	Connection conn = null;	//오라클 연결
	PreparedStatement pstmt = null; //SQL 문장
	ResultSet rs = null;	//SQL 실행결과(SELECT절에서만 사용)
	
	String dbUrl = "jdbc:oracle:thin:@localhost:1521/xe";
	String dbID = "scott_05";		//계정
	String dbPassword = "tiger";	//비밀번호
	
	//도서 추가
	@Override
	public int bookInsert(BookDTO dto) {
		System.out.println("BookDAOImpl - bookInsert()");
		System.out.println(dto.getBookId());
		int insertCnt = 0;
		String query = "INSERT INTO mvc_book_tbl(bookId, title, author, publisher, price) "
				+ "VALUES((SELECT NVL(MAX(bookId)+1, 1) FROM mvc_book_tbl), ?, ?, ?, ?)";	//?는 PreparedStatement로 하단에서 완성
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword); //오라클 연결
			pstmt = conn.prepareStatement(query); //SQL문 작성
			pstmt.setString(1, dto.getTitle()); //(?의 위치, 값)
			pstmt.setString(2, dto.getAuthor());
			pstmt.setString(3, dto.getPublisher());
			pstmt.setInt(4, dto.getPrice());
			insertCnt = pstmt.executeUpdate(); //executeUpdate() => I, U, D의 SQL 실행 => 1:성공 / 0:실패
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
		finally {
			try {
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
			}catch(SQLException e){
				e.printStackTrace();
			}
		}
		return insertCnt;
	}
	
	//수정
	@Override
	public int bookUpdate(BookDTO dto) {
		System.out.println("BookDAOImpl - bookUpdate()");
		int updateCnt = 0;
		String query ="""				
				UPDATE mvc_book_tbl
                SET title = ?, author = ?, publisher = ?, price = ?
                WHERE bookId = ?
                """;	//?는 PreparedStatement로 하단에서 완성
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword); //오라클 연결
			pstmt = conn.prepareStatement(query); //SQL문 작성
			pstmt.setString(1, dto.getTitle()); //(?의 위치, 값)
			pstmt.setString(2, dto.getAuthor());
			pstmt.setString(3, dto.getPublisher());
			pstmt.setInt(4, dto.getPrice());
			pstmt.setInt(5, dto.getBookId());
			updateCnt = pstmt.executeUpdate(); //executeUpdate() => I, U, D의 SQL 실행 => 1:성공 / 0:실패
		} 
		catch (SQLException e) {
			e.printStackTrace();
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
		return updateCnt;
	}

	//삭제
	@Override
	public int bookDelete(int bookId) {
		System.out.println("BookDAOImpl - bookDelete()");
		int deleteCnt = 0;	//SQL문 성공여부 성공은 1 실패는 0
		String query = "DELETE FROM mvc_book_tbl WHERE bookid = ?";
		
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, bookId);
			deleteCnt = pstmt.executeUpdate();
		} 
		catch (SQLException e) {
			deleteCnt = 0;
			e.printStackTrace();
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
	
	//----------------조회----------------
	
	//아이디로 조회
	@Override
	public BookDTO selectBookID(int bookId) {
		BookDTO dto = new BookDTO();
		String query = "SELECT bookId, title, author, publisher, price, pubdate "
				+ "FROM mvc_book_tbl WHERE bookId = ?";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, bookId);
			
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				dto.setBookId(rs.getInt("bookId"));
				dto.setTitle(rs.getString("title"));
				dto.setAuthor(rs.getString("author"));
				dto.setPublisher(rs.getString("publisher"));
				dto.setPrice(rs.getInt("price"));
				dto.setPubdate(rs.getString("pubdate"));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			return dto;
		}
		finally {
			try {
				Thread.sleep(2000);
				if(rs != null) rs.close();
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
			}
			catch (SQLException e) {
				e.printStackTrace();
				return null;
			}
			catch (InterruptedException e) {
			}
		}
		return dto;
	}
	
	//제목으로 조회
	@Override
	public BookDTO selectBookTitle(String title) {
		BookDTO dto = new BookDTO();
		String query = "SELECT bookId, title, author, publisher, price, pubdate "
				+ "FROM mvc_book_tbl WHERE title = ?";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, title);
			
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				dto.setBookId(rs.getInt("bookId"));
				dto.setTitle(rs.getString("title"));
				dto.setAuthor(rs.getString("author"));
				dto.setPublisher(rs.getString("publisher"));
				dto.setPrice(rs.getInt("price"));
				dto.setPubdate(rs.getString("pubdate"));
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
			return null;
		}
		finally {
			try {
				Thread.sleep(2000);
				if(rs != null) rs.close();
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
			}
			catch (SQLException e) {
				e.printStackTrace();
				return dto;
			}
			catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
		return dto;
	}

	
	//전체 제목 목록 조회
	//List를 통해 dao에 저장
	public List<BookDTO> selectAllBook() {
		List<BookDTO> dtoList = new ArrayList<BookDTO>();
		String query = "SELECT * FROM mvc_book_tbl";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			
			System.out.println("/////////전체 책 정보를 조회합니다./////////");
			while(rs.next()){
				BookDTO dto = new BookDTO();
				dto.setBookId(rs.getInt("bookId"));
				dto.setTitle(rs.getString("title"));
				dto.setAuthor(rs.getString("author"));
				dto.setPublisher(rs.getString("publisher"));
				dto.setPrice(rs.getInt("price"));
				dto.setPubdate(rs.getString("pubdate"));
				dtoList.add(dto);
			}
		}
		catch(SQLException e) {
			e.printStackTrace();
			return dtoList;
		}
		finally {
			try {
				
				if(rs != null) rs.close();
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
			}
			catch(SQLException e){
				e.printStackTrace();
			}
		}
		return dtoList;
	}
}
