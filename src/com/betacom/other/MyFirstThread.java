package com.betacom.other;

import java.time.LocalDateTime;

import com.betacom.utils.Utilities;

import lombok.extern.slf4j.Slf4j;

@Slf4j
//runnable fa girare i thread, le nuove tecnologie si basano su virtualThread (molto più veloci)
public class MyFirstThread implements Runnable {

	@Override
	public void run() {
		log.debug("MyFirstThread begin at: {}", Utilities.dateToString("EEEE dd/MM/yyyy HH:mm:ss.SSS", LocalDateTime.now()));
		
		for(int i = 0; i <= 20; i++ ) {
			log.debug("Runnable in esecuzione: {} ", i);
		}
		log.debug("MyFirstThread ended at: {}", Utilities.dateToString("EEEE dd/MM/yyyy HH:mm:ss.SSS", LocalDateTime.now()));
	}

}
