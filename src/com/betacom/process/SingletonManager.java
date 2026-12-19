package com.betacom.process;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.other.CallSingleton;
import com.betacom.singleton.SingletonSample;

public class SingletonManager implements GeneralProcess {

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin SingletonManager");
		
		Integer i = SingletonSample.getInstance().computeInteger();
		System.out.println("Indice del singleton: "+ i);
		
		new CallSingleton().call();
		
		return false;
	}

}
