package com.betacom.other;

import com.betacom.singleton.SingletonSample;

public class CallSingleton {

	public void call() {
		Integer i = SingletonSample.getInstance().computeInteger();
		System.out.println("valore del singleton da CallSingleton: "+ i);
	}
}
