package com.betacom.process;

import java.util.ArrayList;
import java.util.List;

import com.betacom.enums.Reparto;
import com.betacom.exception.AcademyException;
import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.Impiegato;


public class ListManager implements GeneralProcess{

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin ListManager");
		
		List<Impiegato> lI = load();
		listImpiegati(lI, "Dopo creazione");
		
		System.out.println("*** item 5 ***");
		System.out.println(lI.get(5));
		
		try {
			System.out.println("item cancellato: " + removeImpiegato(lI, 5));
			listImpiegati(lI, "Dopo cancellazione");
			System.out.println("*** item 5 ***");
			System.out.println(lI.get(5));
			System.out.println("item cancellato: " + removeImpiegato(lI, "Arancioni"));
		} catch (AcademyException e) {
			System.out.println(e.getMessage());
		}
		
		lI.add(new Impiegato("Mario", "Rossi", "M", 1000, "LOGISTICA"));
		listImpiegati(lI, "Dopo Mario Rossi");
		
		increaseSalary(lI, "IT", 1.5);
		listImpiegati(lI, "Dopo salario");
		
		return false;
	}
	
	private List<Impiegato> load() {
		List<Impiegato> lI = new ArrayList<Impiegato>();
		lI.add(new Impiegato("Anna", "Rossi", "f", 2000, "IT"));
		lI.add(new Impiegato("Luca", "Verdi", "M", 1000, "PRODUZIONE"));
		lI.add(new Impiegato("Luigi", "Bianchi", "M", 2000, "IT"));
		lI.add(new Impiegato("Sara", "Gialli", "f", 1500, "LOGISTICA"));
		lI.add(new Impiegato("Agostino", "Grigi", "M", 2000, "IT"));
		lI.add(new Impiegato("Marco", "Rossi", "M", 1000, "PRODUZIONE"));
		lI.add(new Impiegato("Mario", "Viola", "M", 2000, "IT"));
		lI.add(new Impiegato("Luca", "Arancioni", "M", 1500, "LOGISTICA"));
		lI.add(new Impiegato("Anna", "Neri", "f", 1000, "PRODUZIONE"));
		return lI;
	}
	
	private void listImpiegati(List<Impiegato> lI, String title) {
		System.out.println("********" + title + "*********");
		int pos = 0;
		for (Impiegato it : lI) {
			System.out.println(pos + "---" + it);
			pos++;
		}
	}
	
	private Impiegato removeImpiegato(List<Impiegato> lI, int pos) throws AcademyException {
		if(pos >= lI.size()) 
			throw new AcademyException("Pos invalido:" + pos + " max: " + lI.size());
		
		Impiegato r = lI.get(pos);
		lI.remove(pos);
		return r;
	}
	
	private Impiegato removeImpiegato(List<Impiegato> lI, String cognome) throws AcademyException{
        int pos = 0;
        for(Impiegato it:lI) {
            if(cognome.equals(it.getCognome()))
                return removeImpiegato(lI, pos);
            pos++;
        }
        throw new AcademyException("cognome " + cognome + " non trovato dentro la lista");
    }
	
	private void increaseSalary(List<Impiegato> lI, String reparto, double f) {
		for(Impiegato it : lI) {
			if(it.getReparto() == Reparto.valueOf(reparto))
				it.setSalary(it.getSalary() * f);
		}
	}
	
	
	
}
