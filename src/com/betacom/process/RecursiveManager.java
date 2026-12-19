package com.betacom.process;

import com.betacom.interfaces.GeneralProcess;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class RecursiveManager implements GeneralProcess{

	@Override
	public boolean execute() throws Exception {
		log.debug("Begin RecursiveManager");
		
		int num = 3, result = 0;
		
		result = factorial(num);
		log.debug("factorial di {} = {}", num, result);
		
		
		return false;
	}

	private int factorial(int n) {
		log.debug("factorial {}", n);
		if (n != 0)
			return n = n * factorial(n - 1);
		else
			return 1;
	}
}
