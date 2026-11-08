package com.shu.library.dao;

import java.sql.SQLException;
import java.util.List;

import com.shu.library.dto.Member;

public interface MemberDAO {
	List<Member> findAll() throws SQLException;
}
