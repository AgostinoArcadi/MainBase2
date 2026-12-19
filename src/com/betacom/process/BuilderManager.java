package com.betacom.process;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.Negozio;

public class BuilderManager implements GeneralProcess {

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin BuilderManager");
		
		Negozio negozio = Negozio.builder()
//				.codice(21)
				.proprietario("Mario Rossi")
				.indirizzo("Via Roma 43 - Torino")
				.isCentroCommerciale(false)
				.build();
		
		System.out.println(negozio);
		
		return false;
	}

}
