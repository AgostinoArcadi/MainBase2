package com.betacom.process;

import java.util.ArrayList;
import java.util.List;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.GenericsResponse;
import com.betacom.objects.Impiegato;
import com.betacom.objects.User;

public class GenericsManager implements GeneralProcess{

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin GenericsManager");
		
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
		
		GenericsResponse<Impiegato, String> resp = new GenericsResponse<Impiegato, String>();
		resp.setRc(true);
		resp.setOther("tutto ok");
		resp.setData(lI);
		System.out.println(resp);
		
		List<User> lU = new ArrayList<User>();
		lU.add(new User("Mario", "Rossi", "m", 2002, 4, 1));
		lU.add(new User("Gianna", "Verdi", "f", 2003, 12, 30));
		lU.add(new User("Anna", "Neri", "f", 2001, 1, 13));
		lU.add(new User("Marco", "Grigi", "m", 2000, 9, 21));
		
		GenericsResponse<User, Integer> r1 = new GenericsResponse<User, Integer>();
		r1.setRc(true);
		r1.setOther(4877042);
		r1.setData(lU);
		System.out.println(r1);
		
		
		return false;
	}

}
