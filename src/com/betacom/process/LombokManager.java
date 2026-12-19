package com.betacom.process;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.LombokObject;
import com.betacom.objects.ObjectFiglio;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class LombokManager implements GeneralProcess {

	@Override
	public boolean execute() throws Exception {
		log.info("Begin LombokManager");
		
		LombokObject obj = new LombokObject();
		obj.setNome("Anna");
		obj.setCognome("Neri");
		obj.setIndirizzo("via uno");
		obj.setSesso(false);
		log.debug(obj.toString());
		
		obj = new LombokObject("Mario", "Verdi", "via due", true);
		log.debug(obj.toString());
		
		obj = LombokObject.builder()
				.cognome("Bianchi")
				.nome("Gianni")
				.indirizzo("Via tre")
				.sesso(true)
				.build();
		log.debug(obj.toString());
		
		ObjectFiglio fi = ObjectFiglio.builder()
                .nome("Bianca")
                .cognome("Bianchi")
                .indirizzo("Via xxx")
                .citta("LOMBOK")
                .sesso(false)
                .build();

		log.error("obj: " + fi);
		
		return false;
	}

}
