package com.betacom.dao;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import com.betacom.exception.AcademyException;
import com.betacom.objects.Cliente;
import com.betacom.objects.Dipendenti;
import com.betacom.singleton.SqlConfiguration;
import com.betacom.utils.GestioneSQL;
import com.betacom.utils.Utilities;

public class DipendentiDAO {
	
	private GestioneSQL db = new GestioneSQL();
	
	public int insert(String queryName, Dipendenti dip) throws Exception {
		Object[] params = new Object[] {
				dip.getNome(),
				dip.getCognome(),
				dip.getDataAssunzione(),
				dip.getTelefono(),
				dip.getMansione(),
				dip.getStipendio(),
				dip.getIdUfficio()
		};
		
		String query = SqlConfiguration.getInstance().getQuery(queryName);
		
		return db.save(query, params, true);
	}
	
	public int delete(Integer id) throws Exception {
		if(id == null) 
			throw new AcademyException("id non caricato");
		
		Object[] params = new Object[] {id};
		
		String query = "delete from dipendenti where id_dipendente = ?";
		return db.save(query, params, false);
	}
	
	public List<Dipendenti> findAll() throws Exception {
		List<Map<String, Object>> r = db.list(SqlConfiguration.getInstance().getQuery("query.dipendenti"));
		return buildDipendentiList(r);
	}
	
	public List<Dipendenti> findGeneric(String queryName, Object[] params) throws Exception {
		String query = SqlConfiguration.getInstance().getQuery(queryName);
		List<Map<String, Object>> r = db.list(query, params);
		return buildDipendentiList(r);
	}
	
	public Optional<Dipendenti> findById(Integer id) throws Exception {
		String query = SqlConfiguration.getInstance().getQuery("query.dipendenti_byId");
		Object[] param = new Object[] {id};
		
		Map<String, Object> d = db.get(query, param);
		
		if(d == null)
			return Optional.empty();
		
		return Optional.ofNullable(Dipendenti.builder()
				.idDipendente((Integer)d.get("id_dipendente"))
				.nome(d.get("nome").toString())
				.cognome(d.get("cognome").toString())
				.dataAssunzione(Utilities.dateToLocalDate(d.get("data_assunzione")))
				.telefono(d.get("telefono").toString())
				.mansione(d.get("mansione").toString())
				.stipendio(((BigDecimal)d.get("stipendio")).doubleValue())
				.idUfficio((Integer)d.get("id_ufficio"))
				.build());
	}
	
	public Long count(String queryName) throws Exception {
		String query = SqlConfiguration.getInstance().getQuery(queryName);
		return db.count(query);
	}
	
	public Long count(String queryName, Object[] params) throws Exception {
		String query = SqlConfiguration.getInstance().getQuery(queryName);
		return db.count(query, params);
	}
	
	private List<Dipendenti> buildDipendentiList(List<Map<String, Object>> r) {
		return r.stream()
				.map(d -> Dipendenti.builder()
						.idDipendente((Integer)d.get("id_dipendente"))
						.nome(d.get("nome").toString())
						.cognome(d.get("cognome").toString())
						.dataAssunzione(Utilities.dateToLocalDate(d.get("data_assunzione")))
						.telefono(d.get("telefono").toString())
						.mansione(d.get("mansione").toString())
						.stipendio(((BigDecimal)d.get("stipendio")).doubleValue())
						.idUfficio((Integer)d.get("id_ufficio"))
						.build()
						).collect(Collectors.toList());
	}

}
