package com.betacom.process;

import java.time.LocalDateTime;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.other.MyFirstThread;
import com.betacom.other.MySecondThread;
import com.betacom.utils.Utilities;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ThreadManager implements GeneralProcess {@Override
	public boolean execute() throws Exception {
		log.debug("Begin ThreadManager");
		
		Thread t = new Thread(new MyFirstThread());
		
		MySecondThread secondT = new MySecondThread();
		Thread t1 = new Thread(secondT);
		
		log.debug("Thread strted....");
		t.start();
		
		t1.start();
		Thread.sleep(5*1000); //wait 5 seconds
		secondT.chiudi();
		
		log.debug("ThreadManager ended at: {}", Utilities.dateToString("EEEE dd/MM/yyyy HH:mm:ss.SSS", LocalDateTime.now()));
		
		
		
		
		
		
		
		
		return false;
	}

}
