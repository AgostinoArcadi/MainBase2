package com.betacom.process;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutput;
import java.io.ObjectOutputStream;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.objects.Address;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SerializzazioneManager implements GeneralProcess{

	@Override
	public boolean execute() throws Exception {
		log.debug("Begin SerializzazioneManager");
		
		Address a = new Address();
		a.setCity("Roma");
		a.setStreet("Via Gialla");
		a.setName("Mario Verdi");
		a.setSesso(true);
		a.setDesc("ciao");
		a.setPwd("LaMiaPwd");
		
		try(FileOutputStream fout = new FileOutputStream("C:\\Users\\Utente\\OneDrive\\Desktop\\Betacom\\address.txt")) {
			ObjectOutputStream oos = new ObjectOutputStream(fout);
			oos.writeObject(a);
			oos.flush();
			oos.close();
			
			log.debug("Object created: {}", a);
		} catch(IOException e) {
			e.printStackTrace();
		}
		
		
		return false;
	}

}
