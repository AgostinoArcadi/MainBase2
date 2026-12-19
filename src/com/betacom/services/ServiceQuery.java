package com.betacom.services;

import java.util.List;
import java.util.Map;

import com.betacom.dao.DipendentiDAO;
import com.betacom.exception.AcademyException;
import com.betacom.objects.Dipendenti;
import com.betacom.singleton.SqlConfiguration;
import com.betacom.utils.GestioneSQL;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ServiceQuery {
	
	private GestioneSQL db = new GestioneSQL();
	private DipendentiDAO dao = new DipendentiDAO();
	
	public void executeQuery() {
		log.info("ExecuteQuery...");
		
		listAllTable();
		getAllDipendenti();
		getDipendenteWithParameters("impiegato", 4);
		getDipendentiById(5);
		getCount("query.dipendenti");
		getCount("query.dipendenti_mansione_ufficio", "impiegato", 4);
	}
	
	private void listAllTable() {
		List<String> tN = db.tableList();
		tN.forEach(t -> log.debug("table: {}", t));
	}
	
	private void getAllDipendenti() {
		log.debug("getAllDipendenti***** {}", SqlConfiguration.getInstance().getQuery("query.dipendenti"));
		DipendentiDAO dao = new DipendentiDAO();
		try {
			List<Dipendenti> lD = dao.findAll();
			lD.forEach(d -> log.debug(d.toString()));
			
		} catch (Exception e) {
			log.error("Errore getAllDipendenti: {}", e.getMessage());
		}
	}
	
	/*
	 * queri with parameters
	 */
	private void getDipendenteWithParameters(String mansione, Integer ufficio) {
		log.debug("getDipendenteWithParameters***** {}", SqlConfiguration.getInstance().getQuery("query.dipendenti_mansione_ufficio"));
		try {
			List<Dipendenti> lD = dao.findGeneric("query.dipendenti_mansione_ufficio", new Object[] {mansione, ufficio});
			lD.forEach(d -> log.debug(d.toString()));
		} catch (Exception e) {
			log.error("Errore getDipendenteWithParameters: {}", e.getMessage());
		}
	}
	
	/*
	 * queri with single parameter
	 */
	private void getDipendentiById(Integer id) {
		log.debug("getDipendentiById***** {}", SqlConfiguration.getInstance().getQuery("query.dipendenti_byId"));
		try {
			Dipendenti d = dao.findById(id)
					.orElseThrow(() -> new AcademyException("id non trovato in db: " + id));
			log.debug(d.toString());
			
		} catch (Exception e) {
			log.error("Errore getDipendentiById: {}", e.getMessage());
		}
	}
	
	private void getCount(String query) {
		log.debug("getCount***** {}", SqlConfiguration.getInstance().getQuery(query));
		try {
			log.debug("count trovato: {}", dao.count(query));
			
		} catch (Exception e) {
			log.error("Errore getCount: {}", e.getMessage());
		}
	}
	
	private void getCount(String query, String mansione, Integer ufficio) {
		log.debug("getCount***** {}", SqlConfiguration.getInstance().getQuery(query));
		try {
			log.debug("count con parametri trovato: {}", dao.count(query, new Object[] {mansione, ufficio}));
			
		} catch (Exception e) {
			log.error("Errore getCount: {}", e.getMessage());
		}
	}
}
