package com.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProductDB {
	
	Connection conn = null;
	
	public ProductDB() {
		try {
			conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/product", "postgres", "test");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void save(Product p) {
		// TODO Auto-generated method stub
		
		String query = "insert into Prod(name, type, place, warrenty) values (?,?,?,?)";
		try {
			PreparedStatement st = conn.prepareStatement(query);
			st.setString(1, p.getName());
			st.setString(2, p.getType());
			st.setString(3, p.getplace());
			st.setInt(4, p.getWarrenty());
			st.execute();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public List<Product> getAll() {
		// TODO Auto-generated method stub
		List<Product> prods = new ArrayList<>();
		String query = "select name, type, place, warrenty from Prod";
		try {
			PreparedStatement st = conn.prepareStatement(query);
			ResultSet rs = st.executeQuery();
			while(rs.next()) {
				Product p = new Product();
				p.setName(rs.getString(1));
				p.setType(rs.getString(2));
				p.setplace(rs.getString(3));
				p.setWarrenty(rs.getInt(4));
				prods.add(p);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return prods;
	}

	

}
