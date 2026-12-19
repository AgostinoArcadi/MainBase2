package com.betacom.process;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.Impiegato;
import com.betacom.objects.ImpiegatoStream;

public class StreamManager implements GeneralProcess{

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin StreamManager");
		
		/*
		 * creare List tramite stream = area di memoria usata per manipolare dati
		 * con stream si possono concatenare n operazioni
		 * usando .toList() la lista diventa immutabile (non puoi aggiungere impiegati ecc.), invece
		 * usando .collect(Collectors.toList()) è modificabile, perchè collect prende la lista da
		 * Collectors che la trasforma
		 */
		List<Impiegato> lI = Stream.of(
				new Impiegato("Mario", "Rossi", true, 1200.0),
				new Impiegato("Anna", "Verdi", false, 1400.0),
				new Impiegato("Marco", "Bianchi", true, 2200.0),
				new Impiegato("Luca", "Neri", true, 1550.0),
				new Impiegato("Sara", "Grigi", false, 1300.0),
				new Impiegato("Giulia", "Gialli", false, 2000.0),
				new Impiegato("Giuseppe", "Arancioni", true, 3200.0),
				new Impiegato("Franco", "Blu", true, 15000.0)
				).collect(Collectors.toList());
		
		lI.forEach(it -> System.out.println(it));
		
		/*
		 * creare stream con builder
		 */
		Stream<String> streamBuilder = Stream.<String> builder()
				.add("lunedi")
				.add("martedi")
				.add("mercoledi")
				.add("giovedi")
				.add("venerdi")
				.add("sabato")
				.add("domenica")
				.build();
		String[] giorni = streamBuilder.toArray(size -> new String[size]);
		System.out.println("giorni length: " + giorni.length + " giorni[4]: " + giorni[4]);
		
		/*
		 * creare random
		 */
		Random ran = new Random();
		Stream<Long> sR = Stream.generate(() -> ran.nextLong()).limit(10);
		sR.forEach(n -> System.out.println(n));
		
		/*
		 * generazione di dati primitivi
		 */
		System.out.println("Generazione dati primitivi");
		IntStream intstream = IntStream.range(3, 15);
		intstream.forEach(i -> System.out.println(i));
		
		/*
		 * filtro
		 */
		lI.stream()
			.filter(im -> im.getSesso())
			.filter(im -> im.getSalary() > 2000)
			.forEach(im -> System.out.println(im));
		
		/*
		 * map = mappare un oggetto su un altro oggetto
		 */
		List<ImpiegatoStream> lIS = lI.stream()
				.filter(im -> im.getSesso())
				.filter(im -> im.getSalary() > 2000)
				.map(imp -> new ImpiegatoStream(imp.getNome(), imp.getCognome()))
				.toList();
		lIS.forEach(i -> System.out.println(i));
		
		/*
		 * count
		 */
		System.out.println("**** count ****");
		long count = lI.stream()
				.filter(im -> !im.getSesso())
				.count();
		System.out.println("Numero femmine: " + count);
		
		/*
		 * match
		 */
		boolean rM = lI.stream()
				.filter(im -> im.getSesso())
				.anyMatch(im -> im.getSalary() > 5000);
		System.out.println("Result del match: " + rM);
		
		
		return false;
	}

}
