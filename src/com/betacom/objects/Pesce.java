package com.betacom.objects;

import com.betacom.interfaces.Animale;
import com.betacom.interfaces.Preda;
import com.betacom.interfaces.Predatore;

public class Pesce implements Animale, Predatore, Preda {

	@Override
	public void sonoUnaPreda() {
		System.out.println("Sono un pesce e sono una preda");
	}

	@Override
	public void sonoUnPredatore() {
		System.out.println("Sono un pesce e sono un predatore");
	}

	@Override
	public void sonoUnAnimale() {
		
	}

}
