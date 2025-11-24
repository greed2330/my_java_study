package jdbc.mvc.service;

import java.util.List;

import jdbc.mvc.dao.PhoneDAOImpl;
import jdbc.mvc.dto.PhoneDTO;

public class PhoneServiceImpl implements PhoneService {
	PhoneDAOImpl dao = PhoneDAOImpl.getDao();
	private static PhoneServiceImpl psi;
	
	public static PhoneServiceImpl getPsi() {
		if(psi==null) {
			psi = new PhoneServiceImpl();
		}
		return psi;
	}
	
	@Override
	public int insertPhone(PhoneDTO dto) {
		return dao.insertPhone(dto);
	}

	@Override
	public int updatePhone(PhoneDTO dto) {
		return dao.updatePhone(dto);
	}

	@Override
	public int deletePhone(int userNo) {
		return dao.deletePhone(userNo);
	}

	@Override
	public PhoneDTO selectUserNo(int userNo) {
		return dao.selectUserNo(userNo);
	}

	@Override
	public PhoneDTO selectPhoneNo(int PhoneNo) {
		return dao.selectPhoneNo(PhoneNo);
	}

	@Override
	public List<PhoneDTO> selectAll() {
		return dao.selectAllPhone();
	}

}
