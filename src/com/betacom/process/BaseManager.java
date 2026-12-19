package com.betacom.process;
import java.util.ArrayList;
import java.util.Scanner;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.User;
import com.betacom.utils.PromozioneAutomatica;

public class BaseManager implements GeneralProcess{

	@Override
	public boolean execute() throws Exception {
		
		System.out.println("begin BaseManager");
		
		/*
		 * primitives
		 * name     bit     byte     range valore
		 * byte     0       1        -128 +127
		 * int      32      4        +- 2*10 9
		 * short    16      2        -32678 +32767
		 * long     64      8        +/- 9*10 ^18
		 * float    32      4        348282347 - 10 ** 38 7 cifre dopo la virgola
		 * double   64      8         // 15 cifre dopo la virgola
		 */
		byte b = 127;
		int i = 2_000_000_000;
		short s = 32767;
		long l = 123456789;
		double d = 1234;
		boolean bool = true; //flase
		char c = 'a';
		
		String str = "Sono una stringa" + "\n";
		System.out.print(str);
		System.out.print(str);
		
		//Scanner sc = new Scanner(System.in);
		//ystem.out.print("Nome:");
		//String nome = sc.next();
		//System.out.println("valore di nome:" + nome.toUpperCase());
		
		/*
		 * operatori logici
		 * ! not
		 * && and
		 * || or
		 * == uguale
		 * < > <= >= minore maggiore
		 */
		
		String parola = "  ciao    ";
		System.out.println(parola.trim());
		
		String frase = "ciao sono agostino";
		System.out.println(frase.substring(5, 12));
		
		PromozioneAutomatica.metodo(10);
		PromozioneAutomatica.metodo(d);
		PromozioneAutomatica.metodo(frase);
		
		Integer[] numeri = {1, 2, 3, 5, null, 5};
		Integer[] numeri2 = new Integer[4];
		
		for (Integer num : numeri) {
			System.out.println(num);
		}
		
		String[] [] multi = new String[3] [4];
		multi[0] [0] = "ciao";
		
		for (int ind = 0; ind < multi.length; ind++) {
		    for (int ind2 = 0; ind2 < multi[ind].length; ind2++) {
		        multi[ind][ind2] = "riga" + ind + " colonna" + ind2;
		    }
		}
		
		for (int ind = 0; ind < multi.length; ind++) {
		    for (int ind2 = 0; ind2 < multi[ind].length; ind2++) {
		    	System.out.println(multi[ind][ind2]);
		    }
		}
		
		ArrayList<String> lista = new ArrayList<String>();
		lista.add("Pietro");
		lista.add("Anna");
		lista.remove(1);
		for(String nome : lista) {
			System.out.println(nome);
		}
		
		ArrayList<User> listaUser = new ArrayList<User>();
		listaUser.add(new User("Pietro", "Rossi", "M"));
		listaUser.add(new User("Anna", "Verdi", false));
		for(User user : listaUser) {
			System.out.println(user.getNome() + " " + user.getCognome());
			System.out.println(user);
		}
		
		return false;
	}

}
