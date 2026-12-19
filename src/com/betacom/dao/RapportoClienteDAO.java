package com.betacom.dao;

import com.betacom.exception.AcademyException;
import com.betacom.objects.Dipendenti;
import com.betacom.objects.RapportoCliente;
import com.betacom.singleton.SqlConfiguration;
import com.betacom.utils.GestioneSQL;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RapportoClienteDAO {
	private GestioneSQL db = new GestioneSQL();

	public int insert(String queryName, RapportoCliente rap) throws Exception {
		Object[] params = new Object[] {
				rap.getDescrizione(),
				rap.getIdCliente(),
				rap.getIdDipendente(),
				rap.getProva()
		};
		
		String query = SqlConfiguration.getInstance().getQuery(queryName);
		
		return db.save(query, params, true);
	}
	
	public int delete(Integer id) throws Exception {
		if(id == null) 
			throw new AcademyException("id non caricato");
		
		Object[] params = new Object[] {id};
		
		String query = "delete from rapporto_cliente where id_rapporto = ?";
		return db.save(query, params, false);
	}
	
}
