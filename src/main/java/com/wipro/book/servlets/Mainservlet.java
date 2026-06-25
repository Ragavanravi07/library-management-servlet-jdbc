package com.wipro.book.servlets;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.dao.AuthorDAO;
import com.wipro.book.service.Administrator;



@WebServlet("/done")
public class Mainservlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String operation=request.getParameter("operation");
		try {
		if("add".equals(operation)) {
			String result=addbook(request);
			if("success".equals(result)) {
				response.sendRedirect("menu.html");
				}
				else {
					response.sendRedirect("failure.jsp");}
			}
		
		else {	
			String isbn=request.getParameter("isbn");
			BookBean result=viewBook(isbn);
			request.setAttribute("resultbook", result);
			 RequestDispatcher rd =request.getRequestDispatcher("display.jsp");
				    rd.forward(request, response);
		}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

	public String addbook(HttpServletRequest request) {
		 
		 String isbn=request.getParameter("isbn");
		 String book_title =request.getParameter("book_title");
		 char book_type=request.getParameter("book_type").charAt(0);
		 int author_code=Integer.valueOf(request.getParameter("author_code"));
		 float cost=Float.parseFloat(request.getParameter("cost"));
		 AuthorDAO ad=new AuthorDAO();
		 
		 AuthorBean authorbean=ad.getAuthor(author_code);
		 if(authorbean == null) {
			    return "failure";
			}
		 BookBean bookbean=new BookBean();
		 bookbean.setAuthor(authorbean);
		 bookbean.setBookName(book_title);
		 bookbean.setBookType(book_type);
		 bookbean.setCost(cost);
		 bookbean.setIsbn(isbn);
		 
		 Administrator a=new Administrator();
		 return a.addbook(bookbean);
		
		
	}
	
	public BookBean viewBook(String isbn) {
		Administrator a=new Administrator();
		return a.viewBooking(isbn);
	}
}
