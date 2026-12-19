package com.betacom.services;

import com.betacom.dao.ClientiDAO;
import com.betacom.exception.AcademyException;
import com.betacom.objects.Cliente;
import com.betacom.singleton.SqlConfiguration;
import com.betacom.utils.GestioneSQL;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ServiceUpdate {
	private ClientiDAO db = new ClientiDAO();
	
	public void executeUpdate() {
		log.info("Begin ServiceUpdate");
		SqlConfiguration.getInstance().setAutocommit();
		
		int pk = insertClient();
		int rc = updateCliente(pk);
		rc = deleteCliente(pk);
	}
	
	private int insertClient() throws AcademyException {
		log.debug("Insert nuovo cliente");
		int rc = 0;
		
		Cliente cli = Cliente.builder()
				.denominazione("Nuovo cliente srl")
				.pIva("12938438900")
				.indirizzo("Via della camicia, 77")
				.telefono("33704821")
				.build();
		
		try {
			rc = db.insert("update.clienti.insert", cli);
			log.debug("Insert nuovo cliente rc: {}", rc);
			
		} catch (Exception e) {
			log.error("error nel insert cliente: " + e.getMessage());
		}
		return rc;
	}
	
	public int updateCliente(int pk) {
		log.debug("Update cliente pk: {}", pk);
		int rc = 0;
		Cliente cli = new Cliente();
		cli.setIdCliente(pk);
		cli.setDenominazione("Updated srl");
		cli.setTelefono("u32097e03");
				
		try {
			rc = db.update("update.clienti.update", cli);
			log.debug("Cliente {} updated, rows updated: {}", pk, rc);
			
		} catch (Exception e) {
			log.error("error nel update cliente: " + e.getMessage());
		}
		return rc;
	}
	
	public int deleteCliente(int pk) {
		log.debug("Delete cliente pk: {}", pk);
		int rc = 0;
		
		try {
			rc = db.delete(pk);
			log.debug("Cliente {} deleted, rows deleted: {}", pk, rc);
			
		} catch (Exception e) {
			log.error("error nel delete cliente: " + e.getMessage());
		}
		return rc;
	}
}
