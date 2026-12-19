package com.betacom.singleton;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

import com.betacom.exception.AcademyException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class SqlConfiguration {
	private static SqlConfiguration instance = null;
	private static Properties prop = new Properties();
	private static Properties queries = new Properties();
	
	private Connection conn = null;

	private SqlConfiguration() {}
	
	public static SqlConfiguration getInstance() {
		if(instance == null) {
			instance = new SqlConfiguration();
			loadConfiguration();
		}
		return instance;
	}
	
	private static void loadConfiguration() {
		try {
			InputStream input = new FileInputStream("src/sql.properties");
			prop.load(input);
			
			input = new FileInputStream("src/queries.properties");
			queries.load(input);
			
		} catch (IOException e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	private String getProperty(String p) {
		return prop.getProperty(p);
	}
	
	public String retriveDBName() {
		return  getProperty("url").substring(getProperty("url").lastIndexOf("/") + 1);
	}
	
	public String getQuery(String p) {
		return queries.getProperty(p);
	}
	
	public Connection getConnection() throws AcademyException {
		if (conn == null)
			conn = openConnection();
		return conn;
	}
	
	private Connection openConnection() {
		try {
			Class.forName(getProperty("driver"));
			return DriverManager.getConnection(
					getProperty("url"),
					getProperty("user"),
					getProperty("pwd"));
			
		} catch (Exception e) {
			throw new AcademyException("Errore nella connessione" + e.getMessage());
		}
	}
	
	/*
	 * close connection
	 */
	public void closeConnection() throws AcademyException {
		try {
			if (conn != null)
				conn.close();
			conn = null;
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	public void setAutocommit() {
		try {
			if (conn == null)
				throw new AcademyException("Non abbiamo connessioni attive");
			conn.setAutoCommit(true); //autocimmit is setted
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	public void setTransaction() {
		try {
			if (conn == null)
				throw new AcademyException("Non abbiamo connessioni attive");
			conn.setAutoCommit(false); //autocimmit is desetted
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	public void commit() {
		try {
			if (conn == null)
				throw new AcademyException("Non abbiamo connessioni attive");
			conn.commit();
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
	public void rollback() {
		try {
			if (conn == null)
				throw new AcademyException("Non abbiamo connessioni attive");
			conn.rollback();
		} catch (Exception e) {
			throw new AcademyException(e.getMessage());
		}
	}
	
}
