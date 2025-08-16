package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.entity.User;

public class UserDAOImpl implements UserDAO {
    private Connection conn;

    public UserDAOImpl(Connection conn) {
        this.conn = conn;
    }

    @Override
    public boolean userRegister(User us) {
        boolean f = false;
        try {
            String sql = "INSERT INTO user (username, email, password, phonenumber) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, us.getUsername());
            ps.setString(2, us.getEmail());
            ps.setString(3, us.getPassword());
            ps.setString(4, us.getPhonenumber());

           int i=ps.executeUpdate();
           if(i==1) {
        	   f=true;
           }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return f;
    }

	@Override
	public User login(String email, String password) {
		User us=null;
		try {
			String sql="select * from user where email=? and password=? ";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setString(1, email);
			ps.setString(2, password);
			ps.executeQuery();
			
			ResultSet rs=ps.executeQuery();
			while(rs.next()) {
				us=new User();
				us.setId(rs.getInt(1));
				us.setUsername(rs.getString(2));
				us.setEmail(rs.getString(3));;
				us.setPassword(rs.getString(4));
				us.setPhonenumber(rs.getString(5));
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return us;
	}
}
