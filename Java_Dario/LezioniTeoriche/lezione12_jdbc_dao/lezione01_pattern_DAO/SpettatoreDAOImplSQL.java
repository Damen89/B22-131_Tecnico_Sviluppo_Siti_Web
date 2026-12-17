package lezione01_pattern_DAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SpettatoreDAOImplSQL implements SpettatoreDAO{
	
	private ConnessioneDB connessione;
	private Statement statement; //
	private PreparedStatement ps;
	private ResultSet rs;
	

	public SpettatoreDAOImplSQL() {
		this.connessione = new ConnessioneDB();
		this.connessione.connetti();
	}

	@Override
	public List<Spettatore> getAllSpettatori() {
		List<Spettatore> spettatori = new ArrayList<>();
		
		try {
			this.ps = this.connessione.getConn().prepareStatement(GET_ALL);
			
			this.rs = this.ps.executeQuery();
			
			while(rs.next()) {
				//							nomeColonnaDB
				String nome = rs.getString("nome");
				String email = rs.getString("email");
				int numBiglietto = rs.getInt("numero_biglietto");
				
				Spettatore s = new Spettatore(nome, email, numBiglietto);
				spettatori.add(s);
				
			}
			
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
		return spettatori;
	}

	@Override
	public Spettatore getSpettatoreByNumeroBiglietto(int numeroBiglietto) {
		Spettatore spett = null;
		
		try {
			this.ps = this.connessione.getConn().prepareStatement(GET_SPETT_BY_NUMBIGL);
		
			this.ps.setInt(1, numeroBiglietto);
			
			this.rs = this.ps.executeQuery();
			
			if(rs.next()) {
//				spett = new Spettatore(rs.getString("nome"), rs.getString("email"), rs.getInt("numero_biglietto"));
				spett = new Spettatore();
				spett.setNome(rs.getString("nome"));
				spett.setEmail(rs.getString("email"));
				spett.setNumeroBiglietto(rs.getInt("numero_biglietto"));
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return spett;
	}

	@Override
	public void addSpettatore(Spettatore spett) {
		// TODO Auto-generated method stub
		try {
			this.ps = this.connessione.getConn().prepareStatement(ADD);
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void updateSpettatore(Spettatore spett) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteSpettatore(Spettatore spett) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void addSpettatori(List<Spettatore> spetts) {
		// TODO Auto-generated method stub
		
	}

	
}
