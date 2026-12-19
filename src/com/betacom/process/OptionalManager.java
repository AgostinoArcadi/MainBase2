package com.betacom.process;

import java.time.LocalDate;
import java.util.Optional;

import com.betacom.exception.AcademyException;
import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.User;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class OptionalManager implements GeneralProcess{@Override
	public boolean execute() throws Exception {
		log.debug("Begin OptionalManager");
		
		Optional<String> vuoto = Optional.empty(); // optional vuoto
		
		String t = "Pippo";
		Optional<String> nome = Optional.of(t); // caricare un valore diverso da vuoto
		
		String valore = null;
		Optional<String> opt = Optional.ofNullable(valore); // caricare null o diverso da null
		
		if(opt.isPresent())
			log.debug("valore trovato: {}", opt.get()); // .get() dice che abbiamo verificato il valore caricato
		
		if(opt.isEmpty())
			log.debug("Valore non trovato");
		
		nome.ifPresent(n -> log.debug("Valore trovato con ifPresent: {}", n));
		
		Optional<String> def = Optional.empty();
		String risultato = def.orElse("default");
		log.debug("risultato: {}", risultato);
		
		Optional<User> usr = loadUser(true);
		
		/*
		 * metodo base
		 */
		if(usr.isEmpty())
			throw new AcademyException("User non trovato");
		usr.get().setDataNascita(LocalDate.now());
		log.debug("User usr: {}", usr.get());
		
		/*
		 * metodo moderno
		 */
		User u = loadUser(true)
				.orElseThrow(() -> new AcademyException("User non trovato"));
		u.setCertificatoMedico(LocalDate.now());
		log.debug("User u: {}", u);
		
		return false;
	}

	private Optional<User> loadUser(boolean load) {
		User x = null;
		if(load)
			x = new User("Pippo", "Verdi", true);
		
		Optional<User> usr = Optional.ofNullable(x);
		
		return usr;
	}

}
