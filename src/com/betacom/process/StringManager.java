package com.betacom.process;

import java.util.StringTokenizer;

import com.betacom.interfaces.GeneralProcess;

public class StringManager implements GeneralProcess {

	@Override
	public boolean execute() {
		System.out.println("Begin StringManager");
		String nome = "Gerard";
		StringBuilder sb = new StringBuilder();
		sb.append("Buongiorno");
		sb.append(", ");
		sb.append("sono ");
		sb.append(nome);
		
		String res = sb.toString();
		System.out.println(res);
		
		/*
		 * String format
		 */
		String n = "Francese";
		res = String.format("Mio nome è %s, e sono %s", nome, n);
		
		nome = null;
		//nome.equalsIgnoreCase("Gerared") = così verrebbe errore
		if("Gerared".equalsIgnoreCase(nome))
			System.out.println("found");
		
		if(res.contains("sono"))
			System.out.println("trovato");
		else
			System.out.println("non trovato");
		
		/*
		 * string compare, Serve a stabilire l'ordine alfabetico
		 * Risultato > 0 (Positivo): p1 viene dopo p2 nell'alfabeto.
		 * Risultato < 0 (Negativo): p1 viene prima di p2 nell'alfabeto.
		 */
		String p1 = "Samsung";
		String p2 = "Samsung";
		int result = p1.compareTo(p2);
		System.out.println("comapre: " + result);
		
		/*
		 * trasformare int in string
		 */
		int numero = 10;
		String numeroString = String.valueOf(numero);
		System.out.println(numeroString instanceof String);
		
		/*
		 * trasformazione di strin in array
		 */
		String parameters = "token1, token2,token3";
		String[] tokens = parameters.split(",");
		for(String it : tokens) {
			System.out.println("-" + it.trim() + "-");
		}
		
		/*
		 * StringTokenizer
		 */
		StringTokenizer st = new StringTokenizer(parameters, ",");
		while(st.hasMoreElements()) {
			String txt = st.nextToken().trim();
			System.out.println(">" + txt + "<");
		}
		
		/*
		 * substring
		 */
		System.out.println(res.substring(res.indexOf("G")));
		System.out.println(res.substring(res.indexOf("G"), res.indexOf(",")));
		
		/*
		 * replaceFirst e replace
		 */
		String prova = "  Questo è un test per ££ , vediamo il risultato ££";
		String provaR = prova.replaceFirst("££", "Java").trim();
		System.out.println(">" + provaR + "<");
		
		return false;
	}

}
