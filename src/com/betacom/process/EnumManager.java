package com.betacom.process;

import java.util.ArrayList;

import com.betacom.enums.Reparto;
import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.Impiegato;

public class EnumManager implements GeneralProcess{

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin EnumManager");
		
		String valore = "SVILUPPO";
		Reparto rp = null;
		try {
			rp = Reparto.valueOf(valore);
		} catch (IllegalArgumentException e) {
			System.out.println("Valorre invalido. Set Reparto a IT");
			rp = Reparto.valueOf("IT");
		}
		System.out.println(rp.toString());
		
		Impiegato imp = new Impiegato("Mario", "Rossi", "M", 1000, "LOGISTICA");
		System.out.println(imp);
		
		
		ArrayList<Impiegato> impiegati = new ArrayList<Impiegato>();
		impiegati.add(new Impiegato("Anna", "Rossi", "f", 2000, "IT"));
		impiegati.add(new Impiegato("Luca", "Verdi", "M", 1000, "PRODUZIONE"));
		impiegati.add(new Impiegato("Luigi", "Bianchi", "M", 2000, "IT"));
		impiegati.add(new Impiegato("Sara", "Gialli", "f", 1500, "LOGISTICA"));
		impiegati.add(new Impiegato("Agostino", "Grigi", "M", 2000, "IT"));
		impiegati.add(new Impiegato("Marco", "Rossi", "M", 1000, "PRODUZIONE"));
		impiegati.add(new Impiegato("Mario", "Gialli", "M", 2000, "IT"));
		impiegati.add(new Impiegato("Luca", "Arancioni", "M", 1500, "LOGISTICA"));
		impiegati.add(new Impiegato("Anna", "Bianchi", "f", 1000, "PRODUZIONE"));
		impiegati.add(new Impiegato("Anna", "Bianchi", "f", 1000));
		
		System.out.println("----------------");
		for (Impiegato i : impiegati) {
			if(i.getReparto() == Reparto.IT) {
				System.out.println(i);
			}
		}
		
		
		return false;
	}

}
