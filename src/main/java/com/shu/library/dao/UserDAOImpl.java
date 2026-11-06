package com.shu.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.shu.library.connection.ConnectionFactory;
import com.shu.library.dto.User;

public class UserDAOImpl implements UserDAO {

	@Override
	public User findByName(String name) throws SQLException {

		String query = "SELECT id, name, password_hash FROM users WHERE name = ?";

		try (Connection con = ConnectionFactory.requestConnection();
				PreparedStatement pstmt = con.prepareStatement(query);) {

			pstmt.setString(1, name);

			try (ResultSet res = pstmt.executeQuery()) {
				if (res.next()) {

					int id = res.getInt("id");
					String storedName = res.getString("name");
					String passwordHash = res.getString("password_hash");

					User u = new User(id, storedName, passwordHash);
					return u;
				}

			}

		}
		return null;
	}
}
