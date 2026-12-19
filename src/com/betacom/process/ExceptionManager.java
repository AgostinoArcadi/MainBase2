package com.betacom.process;

import com.betacom.exception.AcademyException;
import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.User;

public class ExceptionManager implements GeneralProcess {

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin ExceptionManager");
		
		int p1 = 10;
		int p2 = 0;
		//int rest = p1 / p2;
		
		User user = new User();
		validazioneUser(user);
		
		return false;
	}

	private void validazioneUser(User user) throws AcademyException {
		if(user.getNome() == null)
			throw new AcademyException("Nome user non validato");
		if(user.getCognome() == null)
			throw new AcademyException("Cognome user non validato");
		if(user.getSesso() == null)
			throw new AcademyException("Sesso user non validato");
	}
	
}
