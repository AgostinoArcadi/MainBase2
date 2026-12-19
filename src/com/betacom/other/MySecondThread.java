package com.betacom.other;

import java.time.LocalDateTime;

import com.betacom.utils.Utilities;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MySecondThread implements Runnable {
	private boolean attiva = true;
	
	@Override
	public void run() {
		log.debug("MySecondThread begin at: {}", Utilities.dateToString("EEEE dd/MM/yyyy HH:mm:ss.SSS", LocalDateTime.now()));
		
		while (attiva) {
			try {
				Thread.sleep(1000);
				
			} catch (InterruptedException e) {
				this.attiva = false;
			}
		}
		
		log.debug("MySecondThread ended at: {}", Utilities.dateToString("EEEE dd/MM/yyyy HH:mm:ss.SSS", LocalDateTime.now()));
	}
	
	public void chiudi() {
		log.debug("chiudi is called at: {}", Utilities.dateToString("EEEE dd/MM/yyyy HH:mm:ss.SSS", LocalDateTime.now()));
		this.attiva = false;
	}

}
