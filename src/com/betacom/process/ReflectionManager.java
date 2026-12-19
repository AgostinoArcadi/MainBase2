package com.betacom.process;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

import com.betacom.interfaces.GeneralProcess;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ReflectionManager implements GeneralProcess {

	@Override
	public boolean execute() throws Exception {
		log.debug("Begin ReflectionManager");
		
		String packageName = "com.betacom.objects";
		String className = "MyClassReflection";

		Class cl = Class.forName(packageName + "." + className);
		log.debug("class: {} found", className);

		/*
		 * retrive constructor from selected class
		 */
		Constructor selectedConstructor = null;
		int constructorToSelect = 0;
		Constructor[] ctore = cl.getConstructors();
		
		log.debug("numero di costruttori trovato: {}", ctore.length);
		
		for(Constructor ctore1 : ctore) {
			/*
			 * search parametri per ogni costruttore
			 */
			log.debug(".... numero di parametri trovato per costruttore: {}", ctore1.getParameterCount());
			if(ctore1.getParameterCount() == constructorToSelect) {
				selectedConstructor = ctore1;
			}
			
			Type[] type = ctore1.getGenericParameterTypes();
			for(Type t : type) {
				log.debug("........ tipo parametro: {}", t);
			}
		}
		
		/*
		 * new instance
		 */
		Object myClass = null;
		if(constructorToSelect == 0) {
			myClass = selectedConstructor.newInstance();
			log.debug("new instance dell'object senza parametri");
		}
		if(constructorToSelect == 2) {
			myClass = selectedConstructor.newInstance(10, "Due parametri");
			log.debug("new instance dell'object con 2 parametri (Integer, String)");
		}
		if(constructorToSelect == 3) {
			myClass = selectedConstructor.newInstance(10, "Tre parametri", 500);
			log.debug("new instance dell'object con 3 parametri (Integer, String, Integer)");
		}
		
		introMethods(myClass);
		
		
		return false;
	}

	private void introMethods(Object myClass) throws Exception {
		/*
		 * introspection method
		 */
		Method[] methods = myClass.getClass().getMethods();
		for(Method method : methods ) {
			log.debug("............ method trovato: {}", method.getName());
			if("setId".equals(method.getName()))
				method.invoke(myClass, 10);
			if("setDesc".equals(method.getName()))
				method.invoke(myClass, "desc caricato con reflection");
			if("setP1".equals(method.getName()))
				method.invoke(myClass, 111);
		}
		String methodName = "toString";
		Method method = myClass.getClass().getMethod(methodName);
		String msg = (String) method.invoke(myClass);
		log.debug("toString: {}", msg);
	}
	
}
