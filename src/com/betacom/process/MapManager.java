package com.betacom.process;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

import com.betacom.interfaces.GeneralProcess;

public class MapManager implements GeneralProcess{

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin MapManager");
		
		Map<String, String> map = createMap();
		System.out.println("Numero elementi map: " + map.size());
		
		
		String keySearch = "k4";
		String value = null;
		if(map.containsKey(keySearch)) {
			value = map.get(keySearch);
			System.out.println("valore di: " + keySearch + " = " + value);
		} else {
			System.out.println("valore di " + keySearch + " non trovato ");
		}
		
		value = "v8";
		if(map.containsValue(value)) {
			System.out.println("valore " + value + " trovato");
		} else {
			System.out.println("valore " + value + " non trovato");
		}
		
		
		System.out.println("elemento k6 = " + map.get("k6"));
		map.put("k6", "new value");
		System.out.println("update elemento k6 = " + map.get("k6"));
		
		
		System.out.println("-List map with Entry-");
		for(Entry<String, String> it : map.entrySet()) {
			System.out.println("key: " + it.getKey() + " valore: " + it.getValue());
		}
		
		System.out.println("-List map with key-");
		for(String it : map.keySet()) {
			System.out.println("key: " + it + " valore: " + map.get(it));
		}
		
		mapTest();
		mapTest1();
		
		return false;
	}
	
	private Map<String, String> createMap() {
		Map<String, String> map = new HashMap<String, String>();
		map.put("k1", "v1");
		map.put("k2", "v2");
		map.put("k3", "v3");
		map.put("k4", "v4");
		map.put("k5", "v5");
		map.put("k6", "v6");
		map.put("k7", "v7");
		map.put("k8", "v8");
		map.put("k9", "v9");
		map.put("k10", "v10");
		
		return map;
	}
	
	private void mapTest() {
		String param = "p1=aaaa , p2= bbb, p3= 24, p4=Paolo";
		String[] arrParam = param.replace(" ", "").split(",");
		
		Map<String, String> mappa = new HashMap<String, String>();
		
		for(String it : arrParam) {
			String[] keyValue = it.split("=");
			mappa.put(keyValue[0], keyValue[1]);
		}
		
		System.out.println("------------------");
		for(Entry<String, String> it : mappa.entrySet()) {
			System.out.println("key:" + it.getKey() + " valore:" + it.getValue());
		}
	}
	
	private void mapTest1() {
		List<String> input = new ArrayList<String>();
		input.add("p1=aaaa , p2= bbb, p3= 24, p4=Paolo");
		input.add("par1=10 , par2 = param2, p3= 54");
		input.add("k1=primo , k2 = secondo, k3= terzo");
		input.add("id=10 ,nome= pippo, cognome= verde");
		
		List<Map<String, String>> res = new ArrayList<Map<String, String>>();
		
			for(String itInput : input) {
				String param = itInput;
				String[] arrParam = param.replace(" ", "").split(",");
				
				Map<String, String> mappa = new HashMap<String, String>();
				
				for(String it : arrParam) {
					String[] keyValue = it.split("=");
					mappa.put(keyValue[0], keyValue[1]);
				}
				res.add(mappa);
			}
		
		System.out.println("---------res---------");
		for (int i = 0; i < res.size(); i++) {
		    System.out.println("Map " + i + ":");
		    for (Map.Entry<String, String> it : res.get(i).entrySet()) {
		        System.out.println(it.getKey() + " = " + it.getValue());
		    }
		}
	}

}
