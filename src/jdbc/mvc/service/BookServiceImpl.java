package jdbc.mvc.service;

import java.util.List;
import java.util.Scanner;

import jdbc.mvc.dao.BookDAOImpl;
import jdbc.mvc.dto.BookDTO;


public class BookServiceImpl implements BookService {
	private BookDAOImpl dao = new BookDAOImpl();
	private static BookServiceImpl bsi;
	
	public BookServiceImpl() {
		
	}
	
	//싱글톤
	public static BookServiceImpl getBsi(){
		if(bsi == null) {
			bsi = new BookServiceImpl();
		}
		return bsi;
	}
	
	@Override
	public int bookInsert(BookDTO dto) {
		 return dao.bookInsert(dto);
	}

	@Override
	public int bookUpdate(BookDTO dto){
		return dao.bookUpdate(dto);
	}

	@Override
	public int bookDelete(int bookId){
		return dao.bookDelete(bookId);
	}

	@Override
	public BookDTO bookSearchID(int bookId){
		return dao.selectBookID(bookId);
	}

	@Override
	public BookDTO bookSearchTitle(String title){
		return dao.selectBookTitle(title);
	}
	
	@Override
	public List<BookDTO> selectAllBook(){
		return dao.selectAllBook();
	}
	
}
