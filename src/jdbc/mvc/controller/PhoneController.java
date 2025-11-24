package jdbc.mvc.controller;

import jdbc.mvc.dto.PhoneDTO;
import jdbc.mvc.service.PhoneServiceImpl;
import jdbc.mvc.view.View;

public class PhoneController {
	PhoneServiceImpl service = PhoneServiceImpl.getPsi();
	View view = new View();
	
	//추가
	public void insertPhone(PhoneDTO dto) {
		if(service.insertPhone(dto) == 0) {
			view.ErrorMsg("insert");
		}
		else {
			System.out.println("전화번호 추가 성공");
		}
	}
	//수정
	public void updatePhone(PhoneDTO dto) {
		if(service.updatePhone(dto) == 0) {
			view.ErrorMsg("insert");
		}
		else {
			System.out.println("전화번호 추가 성공");
		}
	}
	//삭제
	public void deletePhone(int userNo) {
		if(service.deletePhone(userNo) == 0) {
			view.ErrorMsg("insert");
		}
		else {
			System.out.println("전화번호 삭제 성공");
		}
	}
	//사용자 번호로 조회
	public void selectUserNo(int userNo) {
		if(service.selectUserNo(userNo) != null) {
			view.PhoneSelect(service.selectUserNo(userNo));
			System.out.println("조회 성공");
		}
		else {
			view.ErrorMsg("select");
		}
	}
	//사용자 전화번호로 조회
	public void selectPhoneNo(int phoneNo) {
		if(service.selectPhoneNo(phoneNo) != null) {
			view.PhoneSelect(service.selectPhoneNo(phoneNo));
			System.out.println("조회 성공");
		}
		else {
			view.ErrorMsg("select");
		}
	}
	
	//전체 전화번호부 조회
	public void selectAllPhone() {
		if(service.selectAll() != null) {
			view.PhoneListAll(service.selectAll());
			System.out.println("전체조회 성공");
		}
		else {
			view.ErrorMsg("select");
		}
	}
}
