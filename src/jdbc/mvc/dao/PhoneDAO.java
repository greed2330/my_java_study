package jdbc.mvc.dao;


import java.util.List;

import jdbc.mvc.dto.PhoneDTO;

public interface PhoneDAO {
	//insert	return 0- sql문 실패
	public int insertPhone(PhoneDTO dto);
	//update
	public int updatePhone(PhoneDTO dto);
	//delete
	public int deletePhone(int userNo);
	//select from userNo
	public PhoneDTO selectUserNo(int userNo);
	//select from phoneNo
	public PhoneDTO selectPhoneNo(int phoneNo);
	//select All
	public List<PhoneDTO> selectAllPhone();
}
