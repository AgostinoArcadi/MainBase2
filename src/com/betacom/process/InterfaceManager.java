package com.betacom.process;

import java.util.ArrayList;

import com.betacom.interfaces.Animale;
import com.betacom.interfaces.GeneralProcess;
import com.betacom.interfaces.Preda;
import com.betacom.interfaces.Predatore;
import com.betacom.objects.Gazella;
import com.betacom.objects.Leone;
import com.betacom.objects.Pesce;

public class InterfaceManager implements GeneralProcess {
	
	@Override
	public boolean execute() throws Exception {
		System.out.println("begin InterfaceManager");
		
		Leone leone = new Leone();
		leone.sonoUnPredatore();
		
		Gazella gazella = new Gazella();
		gazella.sonoUnaPreda();
		
		Pesce pesce = new Pesce();
		pesce.sonoUnaPreda();
		pesce.sonoUnPredatore();
		
		ArrayList<Animale> lA = new ArrayList<Animale>();
		lA.add(gazella);
		lA.add(leone);
		lA.add(pesce);
		
		System.out.println("Identification ->");
		for (Animale it : lA) {
			identification(it);
		}
		
		return false;
	}
	
	private static void identification(Animale o) {
		if(o instanceof Preda) {
			Preda obj = (Preda)o;
			obj.sonoUnaPreda();
		}
		if(o instanceof Predatore) {
			Predatore obj = (Predatore)o;
			obj.sonoUnPredatore();
		}
	}

	
	
	
}
