package jdbc.mvc.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jdbc.mvc.dto.PhoneDTO;

public class PhoneDAOImpl implements PhoneDAO {
	//DB 연결
	Connection conn = null;	//오라클 연결
	PreparedStatement pstmt = null;	//SQL문장
	ResultSet rs = null;	//SQL 실행결과(SELECT에서 사용)
	
	String dbUrl = "jdbc:oracle:thin:@localhost:1521/xe";
	String dbID = "scott_05";		//계정
	String dbPassword = "tiger";	//비밀번호
	
	
	private static PhoneDAOImpl dao;
	
	public static PhoneDAOImpl getDao() {
		if(dao == null) {
			dao = new PhoneDAOImpl(); 
		}
		return dao;
	}
	
	@Override
	public int insertPhone(PhoneDTO dto) {
		int insertCnt = 0;
		String query = "";
		if(dto.getUserID() != null) {
			query = """
				INSERT INTO mvc_phone_tbl(userNo, phoneNo, name, userID)
				VALUES ((SELECT NVL(MAX(userNo)+1, 1) FROM mvc_phone_tbl), ?, ?, ?)
				""";//별칭 지정할 시
		}
		try{
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, dto.getPhoneNo());
			pstmt.setString(2, dto.getName());
			pstmt.setString(3, dto.getUserID());
			insertCnt = pstmt.executeUpdate();
		}
		catch(SQLException e){
			e.printStackTrace();
		}
		finally {
			try {
				if(pstmt != null) pstmt.close();
				if(conn != null) conn.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
		return insertCnt;
	}

	@Override
	public int updatePhone(PhoneDTO dto) {
		int updateCnt = 0;
		String query = """
				UPDATE mvc_phone_tbl
				SET phoneNo = ?, name = ?, userID = ?
				WHERE userNo = ?
				""";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setString(1, dto.getPhoneNo());
			pstmt.setString(2, dto.getName());
			pstmt.setString(3, dto.getUserID());
			pstmt.setInt(4, dto.getUserNo());
			updateCnt = pstmt.executeUpdate();
			
		} catch (SQLException e) {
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

	@Override
	public int deletePhone(int userNo) {
		int deleteCnt = 0;
		String query ="DELETE FROM mvc_phone_tbl WHERE userNo = ?";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, userNo);
			deleteCnt = pstmt.executeUpdate();
		}
		catch(SQLException e) {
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

	@Override
	public PhoneDTO selectUserNo(int userNo) {
		PhoneDTO dto = new PhoneDTO();
		String query = """
				SELECT USERNO,
						PHONENO,
						NAME,
						USERID
				FROM MVC_PHONE_TBL
				WHERE USERNO = ?
				ORDER BY USERNO
				""";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, userNo);
			
			rs = pstmt.executeQuery();
			
			if(rs.next()) {
				dto.setUserNo(userNo);
				dto.setPhoneNo(rs.getString("PHONENO"));
				dto.setName(rs.getString("NAME"));
				dto.setUserID(rs.getString("USERID"));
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
			catch (SQLException e) {
				e.printStackTrace();
				return null;
			}
		}
		return dto;
	}

	@Override
	public PhoneDTO selectPhoneNo(int phoneNo) {
		PhoneDTO dto = new PhoneDTO();
		String query = """
				SELECT USERNO,
						PHONENO,
						NAME,
						USERID
				FROM MVC_PHONE_TBL
				WHERE PHONENO = ?
				ORDER BY USERNO
				""";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			pstmt.setInt(1, phoneNo);
			rs = pstmt.executeQuery();
			if(rs.next()) {
				dto.setUserNo(rs.getInt("USERNO"));
				dto.setPhoneNo(rs.getString("PHONENO"));
				dto.setName(rs.getString("NAME"));
				dto.setUserID(rs.getString("USERID"));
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
			catch (SQLException e) {
				e.printStackTrace();
				return null;
			}
		}
		return dto;
	}

	@Override
	public List<PhoneDTO> selectAllPhone() {
		List<PhoneDTO> dtoList = new ArrayList<PhoneDTO>();
		String query = """
				SELECT USERNO,
						PHONENO,
						NAME,
						USERID
				FROM MVC_PHONE_TBL
				ORDER BY USERNO
				""";
		try {
			conn = DriverManager.getConnection(dbUrl, dbID, dbPassword);
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			
			while(rs.next()) {
				PhoneDTO dto = new PhoneDTO();
				dto.setUserNo(rs.getInt("USERNO"));
				dto.setPhoneNo(rs.getString("PHONENO"));
				dto.setName(rs.getString("NAME"));
				dto.setUserID(rs.getString("USERID"));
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
			catch (SQLException e) {
				e.printStackTrace();
				return null;
			}
		}
		return dtoList;
	}
	
}
