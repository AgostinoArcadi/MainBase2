package com.betacom;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDateTime;

import com.betacom.interfaces.GeneralProcess;
import com.betacom.utils.Utilities;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class MainProcessDynamic {

	private final static String PATH_SERVICES = "com.betacom.process";
	
	public static void main(String[] args) {
		String format = "EEEE dd/MM/yyyy HH:mm:ss.SSS";
		/* base, interface, string, exception, data, enum, list, map, singleton, generics, sequential,
		 * stream, anonima, json, inner, builder, lombok, reflection, serializzazione, thread, sql
		 * recursive, optional
		 */
		String selected = "stream";
		
		log.info("********* MainProcessDynamic is ready to execute: {} - at: {} *********", selected,
				Utilities.dateToString(format, LocalDateTime.now()));
		
		try {
			GeneralProcess processDaEseguire = (GeneralProcess) loadService(selected);
			executeOperation(processDaEseguire);
			
			log.info("********* MainProcessDynamic terminato normalmente - at: {} *********",
					Utilities.dateToString(format, LocalDateTime.now()));
			
		} catch (Exception e) {
			log.error("MainProcessDynamic andato in errore: {}", e.getMessage());
		}
	}
	
	private static Object loadService(String serviceName) throws Exception {
		try {
			
			Class<?> cl = Class.forName(PATH_SERVICES + "." + Utilities.buildClassName(serviceName));
			Object obj = cl.getDeclaredConstructor().newInstance();
			return obj;
		
		} catch (ClassNotFoundException e) {
			throw new Exception("Servizio non previsto: " + serviceName);
		}
	}
	
	private static void executeOperation(GeneralProcess myService) throws Exception {
		try {
			Method method = myService.getClass().getMethod("execute");
			method.invoke(myService);
			
		} catch (SecurityException e) {
			throw new Exception("Errore di sicurezza.." + e.getMessage());
		} catch (IllegalAccessException e) {
			throw new Exception("Errore IllegalAccess" + e.getMessage());
		} catch (IllegalArgumentException e) {
			throw new Exception("Errore IllegalArgument" + e.getMessage());
		} catch (InvocationTargetException e) {            // retrieve error from invoke method (AcademyException)
			e.getCause().printStackTrace();
			throw new Exception(e.getCause().getMessage());
		} catch (NoSuchMethodException e) {
			throw new Exception("metodo 'execute' non trovato" );
		}
	}

}
