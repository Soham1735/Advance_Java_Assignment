package com.sunbeam.daos;

import java.sql.SQLException;
import java.util.List;
import java.util.Map;

import com.sunbeam.pojos.Candidate;

public interface CadidatedDao extends AutoCloseable
{
	Candidate findById(int id) throws Exception;
	List<Candidate> findAll() throws SQLException, Exception;
	int save(Candidate obj);
	int update(Candidate cand);
	int deleteById(int candId);
	int incrvotes(int candId);
	Map<String,Integer> parytyWiseVotes();
	
}