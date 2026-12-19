package com.betacom.services;

import java.time.LocalDate;

import com.betacom.dao.ClientiDAO;
import com.betacom.dao.DipendentiDAO;
import com.betacom.dao.RapportoClienteDAO;
import com.betacom.objects.Cliente;
import com.betacom.objects.Dipendenti;
import com.betacom.objects.RapportoCliente;
import com.betacom.singleton.SqlConfiguration;
import com.betacom.utils.GestioneSQL;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ServicesTransaction {
	
	private final DipendentiDAO daoD;
	private final ClientiDAO daoC;
	private final RapportoClienteDAO daoR;
	private final GestioneSQL db;
	
	public ServicesTransaction() {
		this.daoD = new DipendentiDAO();
		this.daoC = new ClientiDAO();
		this.daoR = new RapportoClienteDAO();
		this.db = new GestioneSQL();
	}
	
	public void executeTransaction() {
		log.info("Begin executeTransaction");
		try {
			SqlConfiguration.getInstance().setTransaction();
			Dipendenti dip = Dipendenti.builder()
					.nome("Maria")
					.cognome("Verdi")
					.dataAssunzione(LocalDate.of(2001, 05, 16))
					.telefono("339097656")
					.mansione("impiegato")
					.stipendio(1500.0)
					.idUfficio(4)
					.build();
			
			int idDip = daoD.insert("update.dipendenti.insert", dip);
			log.debug("Dipendente created: {}", idDip);
			
			Cliente cli = Cliente.builder()
					.denominazione("Transaction srl")
					.pIva("123456789")
					.indirizzo("via cinque")
					.telefono("9876543")
					.build();
			
			int idCli = daoC.insert("update.clienti.insert", cli);
			log.debug("Cliente created: {}", idCli);
			
			RapportoCliente rap = RapportoCliente.builder()
						.descrizione("rapporto transaction")
						.idCliente(idCli)
						.idDipendente(idDip)
						.prova(1)
						.build();
			
			int idRap = daoR.insert("update.rapportoCliente.insert", rap);
			log.debug("RapportoCliente created: {}", idRap);
			
			log.debug("Numero righe cancellate per RapportoCliente: {}", daoR.delete(idRap));
			log.debug("Numero righe cancellate per Cliente: {}", daoC.delete(idCli));
			log.debug("Numero righe cancellate per Dipendenti: {}", daoD.delete(idDip));
			
//			int i = 0;
//			idDip = idDip / 0;
			
			SqlConfiguration.getInstance().commit();
			
		} catch (Exception e) {
			log.error("error found: {}", e.getMessage());
			SqlConfiguration.getInstance().rollback();
		}
	}
	
}
