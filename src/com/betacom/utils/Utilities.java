package com.betacom.utils;

import java.sql.Date;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

import com.betacom.exception.AcademyException;

public class Utilities {
	private static final String PATTERN_DATE = "d/M/yyyy";
	
	/*
	 * trasforma una data a string
	 */
	public static String dateToString(String pattern, LocalDateTime myDate) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern, Locale.ITALIAN);
		
		return myDate.format(formatter);
	}
	
	public static String dateToString(LocalDateTime myDate) {
		return dateToString(PATTERN_DATE, myDate);
	}
	
	public static String dateToString(String pattern, LocalDate myDate) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern, Locale.ITALIAN);
		
		return myDate.format(formatter);
	}

	public static LocalDate stringToDate(String pattern, String myDate) throws AcademyException{
		LocalDate r = null;
		try {
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern, Locale.ITALIAN);
			r = LocalDate.parse(myDate, formatter);
		} catch(DateTimeParseException e) {
			throw new AcademyException("Formato della data invalido: " + myDate + " - Formato previsto: gg/MM/aaaa");
		}
		return r;
	}
	
	public static LocalDate dateToLocalDate(Object value) {
		if(value == null) return null;
		return ((Date)value).toLocalDate();
	}
	
	public static String buildClassName(String name) {
		return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase() + "Manager";
	}
}
