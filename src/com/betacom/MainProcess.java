package com.betacom;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import com.betacom.exception.AcademyException;
import com.betacom.interfaces.GeneralProcess;
import com.betacom.process.ListManager;
import com.betacom.process.LombokManager;
import com.betacom.process.MapManager;
import com.betacom.process.OptionalManager;
import com.betacom.process.RecursiveManager;
import com.betacom.process.ReflectionManager;
import com.betacom.process.SequentialManager;
import com.betacom.process.SerializzazioneManager;
import com.betacom.process.SingletonManager;
import com.betacom.process.StreamManager;
import com.betacom.process.AnonimaManager;
import com.betacom.process.BaseManager;
import com.betacom.process.BuilderManager;
import com.betacom.process.DataManager;
import com.betacom.process.EnumManager;
import com.betacom.process.ExceptionManager;
import com.betacom.process.GenericsManager;
import com.betacom.process.InnerManager;
import com.betacom.process.InterfaceManager;
import com.betacom.process.JsonManager;
import com.betacom.process.StringManager;
import com.betacom.process.ThreadManager;
import com.betacom.utils.Utilities;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MainProcess {

	public static void main(String[] args) {
		String format = "EEEE dd/MM/yyyy HH:mm:ss.SSS";
		String selected = "recursive";
		
		log.info("********* MainProcess is ready to execute: {} at: {} *********", selected,
				Utilities.dateToString(format, LocalDateTime.now()));
		
		Map<String, GeneralProcess> pr = Map.ofEntries(
				Map.entry("base", new BaseManager()),
				Map.entry("interface", new InterfaceManager()),
				Map.entry("string", new StringManager()),
				Map.entry("exception", new ExceptionManager()),
				Map.entry("data", new DataManager()),
				Map.entry("enum", new EnumManager()),
				Map.entry("list", new ListManager()),
				Map.entry("map", new MapManager()),
				Map.entry("singleton", new SingletonManager()),
				Map.entry("generics", new GenericsManager()),
				Map.entry("sequential", new SequentialManager()),
				Map.entry("stream", new StreamManager()),
				Map.entry("anonima", new AnonimaManager()),
				Map.entry("json", new JsonManager()),
				Map.entry("inner", new InnerManager()),
				Map.entry("builder", new BuilderManager()),
				Map.entry("lombok", new LombokManager()),
				Map.entry("reflection", new ReflectionManager()),
				Map.entry("serializzazione", new SerializzazioneManager()),
				Map.entry("thread", new ThreadManager()),
				Map.entry("recursive", new RecursiveManager()),
				Map.entry("optional", new OptionalManager())
				);
		for (String key : pr.keySet()) {
		    System.out.print(key + ", ");
		}
		GeneralProcess ex = pr.get(selected);
		
		if(ex == null) {
			throw new AcademyException("Process non previsto");
		}
		
		try {
			ex.execute();
			log.info("********* MainProcess terminato normalmente - "
					+ Utilities.dateToString(format, LocalDateTime.now()) + " *********");
		} catch (Exception e) {
			e.printStackTrace();
			log.error("Errore durante l'esecuzione: {}", e.getMessage());
		}
		
	}

}
