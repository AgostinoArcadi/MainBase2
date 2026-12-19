package com.betacom.process;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import com.betacom.interfaces.Azione;
import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.Impiegato;

public class AnonimaManager implements GeneralProcess {

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin AnonimaManager");
		
		//classe anonima di un interfaccia funzionale (con un solo metodo)
		Azione a = new Azione() {
			
			@Override
			public void esegui(String param) {
				System.out.println("Azione eseguita con parametro: " + param);
			}
		};
		a.esegui("mio parametro");
		
		/*
		 * trasformazione in lambda
		 */
		Azione a1 = (param) -> metodo(param);
		a1.esegui("param2");
		
		/*
		 * sort
		 */
		List<Impiegato> lI = Stream.of(
				new Impiegato("Mario", "Rossi", true, 1200.0),
				new Impiegato("Anna", "Verdi", false, 1400.0),
				new Impiegato("Marco", "Bianchi", true, 2200.0),
				new Impiegato("Luca", "Neri", true, 1550.0),
				new Impiegato("Sara", "Grigi", false, 1200.0),
				new Impiegato("Giulia", "Gialli", false, 2000.0),
				new Impiegato("Giuseppe", "Arancioni", true, 3200.0),
				new Impiegato("Franco", "Blu", true, 15000.0)
				).collect(Collectors.toList());
		
		lI.sort(new Comparator<Impiegato>() {

			@Override
			public int compare(Impiegato o1, Impiegato o2) {
				//prima o1 poi o2 = ordine crescente
				return Double.compare(o2.getSalary(), o1.getSalary());
			}
			
		});
		lI.forEach(it -> System.out.println(it));
		
		/*
		 * sort con lambda
		 */
		lI.sort((Impiegato o1, Impiegato o2) -> Double.compare(o1.getSalary(), o2.getSalary()));
		System.out.println("Sort con lambda");
		lI.forEach(it -> System.out.println(it));
		
		return false;
	}
	
	private void metodo(String param) {
		System.out.println("Azione eseguita a1: " + param);
		System.out.println("Secondo parametro a1: " + param);
	}

}
