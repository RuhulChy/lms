package com.shu.library.dao;

import java.sql.SQLException;

import com.shu.library.dto.User;

public interface UserDAO {
	User findByName(String name) throws SQLException;
}
