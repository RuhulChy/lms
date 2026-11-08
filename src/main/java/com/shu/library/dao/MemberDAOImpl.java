package com.shu.library.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.shu.library.connection.ConnectionFactory;
import com.shu.library.dto.Member;

public class MemberDAOImpl implements MemberDAO {

	@Override
	public List<Member> findAll() throws SQLException {

		List<Member> members = new ArrayList<Member>();
		String query = "SELECT id, name, email FROM members ORDER BY name";

		try(Connection con = ConnectionFactory.requestConnection();
				PreparedStatement pstmt = con.prepareStatement(query);
				ResultSet res = pstmt.executeQuery()) {

			while(res.next()) {
				int id = res.getInt("id");
				String name = res.getString("name");
				String email = res.getString("email");

				Member m = new Member(id, name, email);
				members.add(m);
			}

		}
		return members;
	}

}
