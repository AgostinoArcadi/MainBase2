package com.betacom.process;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.User;
import com.betacom.utils.Utilities;

public class DataManager implements GeneralProcess {
	private static final String PATTERN_DATE = "d/M/yyyy";
	private static final String PATTERN_DATE_ESTESO = "EEEE dd/MM/yyyy HH:mm:ss";

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin DataManager");
		
		LocalDateTime adesso = LocalDateTime.now();
		System.out.println("adesso: " + adesso);
		
		String r = String.format("Adesso è %s", Utilities.dateToString(PATTERN_DATE_ESTESO, adesso));
		System.out.println(r);
		
		
		LocalDate birthday = Utilities.stringToDate(PATTERN_DATE, "01/04/2002");
		System.out.println(birthday);
		
		User usr = new User("Mario", "Rossi", "m", birthday);
		System.out.println(usr);
		
		usr = new User("Maria", "Verdi", "f", 2000, 12, 12);
		System.out.println(usr);
		System.out.println("Data nascita: " + Utilities.dateToString(PATTERN_DATE, usr.getDataNascita()));
		
		int plusGiorni = 25;
		usr.setDataNascita(usr.getDataNascita().plusDays(plusGiorni));
		System.out.println("Data modificata: " + Utilities.dateToString(PATTERN_DATE, usr.getDataNascita()));
		
		
		usr.setCertificatoMedico(Utilities.stringToDate(PATTERN_DATE, "13/05/2026"));
		System.out.println(usr);
		
		int meseDiValidita = 12;
		LocalDate endDate = usr.getCertificatoMedico().plusMonths(meseDiValidita);
		
		if(LocalDate.now().isAfter(endDate)) {
			System.out.println("Certificato medico scaduto. Data fine validità: " + 
					Utilities.dateToString(PATTERN_DATE, endDate));
		} else {
			System.out.println("Certificato medico valido fino a: " + 
					Utilities.dateToString(PATTERN_DATE, endDate));
		}
		
		return false;
	}

}
