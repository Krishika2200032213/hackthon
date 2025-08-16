package com.user.servlet;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.DAO.UserDAOImpl;
import com.DB.DBConnect;
import com.entity.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet{

	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		try {
			String username=req.getParameter("username");
			String email=req.getParameter("email");
			String password=req.getParameter("password");
			String phonenumber=req.getParameter("phonenumber");
			
			//System.out.println(username+" "+email+" "+password+" "+phonenumber);
			
			User us=new User();
			us.setUsername(username);
			us.setEmail(email);
			us.setPassword(password);
			us.setPhonenumber(phonenumber);
			
			HttpSession session =req.getSession();
			
			UserDAOImpl dao=new UserDAOImpl(DBConnect.getConn());
			boolean f=dao.userRegister(us);
			if(f) {
				//System.out.println("User Register Sucess....");
				session.setAttribute("succMsg","User Register Sucess");
				resp.sendRedirect("login.jsp");
			}
			else {
				//System.out.println("Some Thing went wrong....");
				session.setAttribute("failedMsg","User Register Failed");
				resp.sendRedirect("register.jsp");
			}
			
			
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

}
