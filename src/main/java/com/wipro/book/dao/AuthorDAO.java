package com.wipro.book.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.sun.net.httpserver.Authenticator.Result;
import com.wipro.book.bean.AuthorBean;
import com.wipro.book.util.DBUtil;

public class AuthorDAO {
	Connection con;
	PreparedStatement ps;
	
    public AuthorBean getAuthor(int authorCode) {
    	try {
    	AuthorBean _authorbean=new AuthorBean();
    	con=DBUtil.getDBConnection();
    	ps=con.prepareStatement("select * from author_tbl where author_code=?");
    	ps.setInt(1, authorCode);
    	ResultSet rs=ps.executeQuery();
    	if(rs.next()) {
    		_authorbean.setAuthorCode(rs.getInt(1));
    		_authorbean.setAuthorName(rs.getString(2));
    		_authorbean.setContactNo(rs.getLong(3));
    		return _authorbean;
    	}
    	
    	}
    	catch(Exception e) {
    		e.printStackTrace();
    	}
    	return null;
    }
    
 public AuthorBean getAuthor(String authorName) {
	 try {
	    	AuthorBean _authorbean=new AuthorBean();
	    	con=DBUtil.getDBConnection();
	    	ps=con.prepareStatement("select * from author_tbl where author_name=?");
	    	ps.setString(1, authorName);
	    	ResultSet rs=ps.executeQuery();
	    	if(rs.next()) {
	    		_authorbean.setAuthorCode(rs.getInt(1));
	    		_authorbean.setAuthorName(authorName);
	    		_authorbean.setContactNo(rs.getLong("contact_no"));
	    		return _authorbean;
	    	}
	    	}
	    	catch(Exception e) {
	    		e.printStackTrace();
	    	}
	    	return null;
 }
}
