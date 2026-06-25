package com.wipro.book.service;

import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.BookDAO;

public class Administrator {
    
	public String addbook(BookBean bookBean) {
		if (bookBean != null
		        && !bookBean.getBookName().isEmpty()
		        && !bookBean.getIsbn().isEmpty()
		        && !Character.toString(bookBean.getBookType()).isEmpty()
		        && bookBean.getCost() != 0
		        && !bookBean.getAuthor().getAuthorName().isEmpty()
		        && (bookBean.getBookType() == 'G' || bookBean.getBookType() == 'T')) {
			
			BookDAO b=new BookDAO();
			if(b.createBook(bookBean)==1)
			return "success";

		}
		return "fail";
		
	}
		
		
		
		
		
		
		
		
		
	public BookBean viewBooking(String isbn) {
			BookDAO bookdao=new BookDAO();
			BookBean bookbean=bookdao.fetchBook(isbn);
			
		
			return bookbean;
			
		}
		
	}

