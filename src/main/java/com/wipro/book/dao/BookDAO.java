package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.wipro.book.bean.AuthorBean;
import com.wipro.book.bean.BookBean;
import com.wipro.book.util.DBUtil;

public class BookDAO {
    Connection con;
    PreparedStatement ps,ps2;
    
    public BookBean fetchBook(String isbn) {
    	try {
    		con=DBUtil.getDBConnection();
    		ps=con.prepareStatement("select * from book_tbl where isbn=?");
    		ps.setString(1, isbn);
    		ResultSet rs=ps.executeQuery();
    		if(rs.next()) {
    			AuthorBean _authorbean=new AuthorBean();
    			int authorcode=rs.getInt("author_code");
    			ps2=con.prepareStatement("select * from author_tbl where author_code=?");
    			ps2.setInt(1, authorcode);
    			ResultSet rs2=ps2.executeQuery();
    			if(rs2.next()) {
    				_authorbean.setAuthorCode(authorcode);
    				_authorbean.setAuthorName(rs2.getString(2));
    				_authorbean.setContactNo(rs2.getInt(3));
    			}
    			
    			BookBean _bookbean=new BookBean();
    			_bookbean.setAuthor(_authorbean);
    			_bookbean.setBookName(rs.getString(2));
    			_bookbean.setBookType(rs.getString(3).charAt(0));
    			_bookbean.setCost(rs.getFloat(5));
    			_bookbean.setIsbn(rs.getString(1));
    			
    			return _bookbean;    				
    		}
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    	return null;
    }
    public int createBook(BookBean bookBean) {
    	try {
    		con=DBUtil.getDBConnection();
    		ps=con.prepareStatement("insert into book_tbl values(?,?,?,?,?)");
    		ps.setString(1, bookBean.getIsbn());
    		ps.setString(2,bookBean.getBookName());
    		ps.setString(3,Character.toString( bookBean.getBookType()));
    		AuthorBean authorbean=bookBean.getAuthor();
    		
    		ps.setInt(4,authorbean.getAuthorCode() );
    		ps.setFloat(5, bookBean.getCost());
    		int result=ps.executeUpdate();
    		if(result==1)
    			return 1;
    		
    	}
    	catch(SQLException e) {
    		e.printStackTrace();
    		return 0;
    	}
    	return 0;
    }
	
}
