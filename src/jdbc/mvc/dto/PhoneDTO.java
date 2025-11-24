package jdbc.mvc.dto;



//CREATE TABLE mvc_phone_tbl(	--연락처 TABLE
//		userNo	NUMBER(7) PRIMARY KEY,	--저장된 번호
//		phoneNo	NUMBER(11) NOT NULL UNIQUE,	--폰번호
//		name	VARCHAR2(50) NOT NULL,	--사용자명
//		userID	VARCHAR2(50) DEFAULT '(별칭없음)'--별칭 
//);

//DB에 실제로 데이터를 저장하기 전, 혹은 DB에 저장되어있는 값을 꺼내올때, 데이터가 거쳐갈 저장공간.(휘발성)
public class PhoneDTO {
	private int userNo;
	private String phoneNo;
	private String name;
	private String userID;
	
	private static PhoneDTO dto;	//싱글톤 적용을 위해, static 지정.
	
	public PhoneDTO() {	//기본생성자
	}
	
	//싱글톤 패턴.
	public static PhoneDTO getDto() {
		if(dto == null) {
			dto = new PhoneDTO();
		}
		return dto;
	}

	//getter, setter
	public int getUserNo() {
		return userNo;
	}
	public void setUserNo(int userNo) {
		this.userNo = userNo;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getUserID() {
		return userID;
	}
	public void setUserID(String userID) {
		this.userID = userID;
	}

	//toString
	@Override
	public String toString() {
		return "PhoneDTO [modelNo=" + userNo + ", phoneNo=" + phoneNo + ", name=" + name + ", userID=" + userID + "]";
	}
}
