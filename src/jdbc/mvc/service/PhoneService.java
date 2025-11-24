package jdbc.mvc.service;

import java.util.List;
import jdbc.mvc.dto.PhoneDTO;

public interface PhoneService {
	//전화번호 추가
	public int insertPhone(PhoneDTO dto);
	//수정
	public int updatePhone(PhoneDTO dto);
	//삭제
	public int deletePhone(int userNo);
	//유저 번호로 검색
	public PhoneDTO selectUserNo(int userNo);
	//폰 번호로 검색
	public PhoneDTO selectPhoneNo(int PhoneNo);
	//전체 목록 조회
	public List<PhoneDTO> selectAll();
	
}
