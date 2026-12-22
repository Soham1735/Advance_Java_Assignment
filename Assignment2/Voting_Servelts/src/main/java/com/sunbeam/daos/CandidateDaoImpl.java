package com.sunbeam.daos;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.sunbeam.pojos.Candidate;



public class CandidateDaoImpl extends Dao implements CadidatedDao {

	
	private PreparedStatement stmtfindById;
	private PreparedStatement stmtfindAll;
	private PreparedStatement stmtSave;
	private PreparedStatement stmtUpdate;
	private PreparedStatement stmtDeleteMyId;
	private PreparedStatement stmtincrVotes;
	private PreparedStatement stmtpartyWiseVotes;
	
	public CandidateDaoImpl() throws Exception {
		super();
		// TODO Auto-generated constructor stub
		stmtfindById=con.prepareStatement("SELECT * FROM CANDIDATES WHERE ID=?");
		stmtfindAll=con.prepareStatement("SELECT * FROM CANDIDATES");
		stmtSave=con.prepareStatement("INSERT INTO CANDIDATES(ID,NAME,PARTY,VOTES) VALUES(?,?,?,?)");
		stmtUpdate=con.prepareStatement("UPDATE CANDIDATES SET NAME=?,PARTY=?,VOTES=? WHERE ID=?");
		stmtincrVotes=con.prepareStatement("UPDATE CANDIDATES SET VOTES=VOTES+1 WHERE ID=?");
		stmtpartyWiseVotes=con.prepareStatement("SELECT PARTY,VOTES FROM CANDIDATES");
		stmtDeleteMyId=con.prepareStatement("DELETE FROM CANDIDATES WHERE ID=?");
		
	}
	

	@Override
	public Candidate findById(int id) throws SQLException {
		// TODO Auto-generated method stub
		stmtfindById.setInt(1, id);
		try(ResultSet rs=stmtfindById.executeQuery())
		{
			if(rs.next())
			{
				int Id=rs.getInt("Id");
				String name=rs.getString("Name");
				String party=rs.getString("Party");
				int votes=rs.getInt("votes");
				Candidate cad=new Candidate(Id, name, party, votes);
				return cad;
				
			}
		}
		
		
		
		
		return null;
	}

	@Override
	public List<Candidate> findAll() throws SQLException   {
		// TODO Auto-generated method stub
		try(ResultSet rs=stmtfindAll.executeQuery())
		{
			try {
				ArrayList<Candidate> ans=new ArrayList<>();
				while(rs.next())
				{
					
					int Id=rs.getInt("Id");
					String name=rs.getString("Name");
					String party=rs.getString("Party");
					int votes=rs.getInt("votes");
					Candidate cad=new Candidate(Id, name, party, votes);
				      ans.add(cad);
				     
					
					
				}
				 return ans;
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return null;
	}

	@Override
	public int save(Candidate obj) {
		// TODO Auto-generated method stub
		try {
			stmtSave.setInt(1, obj.getId());
			stmtSave.setString(2, obj.getName());
			stmtSave.setString(3, obj.getParty());
			stmtSave.setInt(4, obj.getVotes());
			int cnt=stmtSave.executeUpdate();
			return cnt;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return 0;
	}

	@Override
	public int update(Candidate obj) {

	    try {
	        stmtUpdate.setString(1, obj.getName());
	        stmtUpdate.setString(2, obj.getParty());
	        stmtUpdate.setInt(3, obj.getVotes());
	        stmtUpdate.setInt(4, obj.getId());

	        int cnt = stmtUpdate.executeUpdate();

	        return cnt;

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }

	    return 0;
	}

	@Override
	public int deleteById(int candId) {
		// TODO Auto-generated method stub
		try {
			stmtDeleteMyId.setInt(1, candId);
			int cnt=stmtDeleteMyId.executeUpdate();
			return cnt;
		}catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public int incrvotes(int candId) {
		// TODO Auto-generated method stub
		try {
			stmtincrVotes.setInt(1, candId);
			int cnt=stmtincrVotes.executeUpdate();
			return cnt;
			
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return 0;
	}

	@Override
	public Map<String, Integer> parytyWiseVotes() {
		// TODO Auto-generated method stub
		try {
			try(ResultSet rs=stmtpartyWiseVotes.executeQuery())
			{
				HashMap<String, Integer> map=new HashMap<>();
				while(rs.next())
				{
					
					String party=rs.getString("Party");
					int votes=rs.getInt("Votes");
					map.put(party, votes);
				}
				return map;
			}
		}catch(Exception e)
		{
			e.printStackTrace();
		}
		return null;
	}

}