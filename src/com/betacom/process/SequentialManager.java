package com.betacom.process;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.betacom.interfaces.GeneralProcess;

public class SequentialManager implements GeneralProcess{

	@Override
	public boolean execute() throws Exception {
		System.out.println("Begin SequentialManager");
		
		String filePath = "C:/Users/Utente/OneDrive/Desktop/Betacom/fileToRead.txt";
		String filePathOut = "C:/Users/Utente/OneDrive/Desktop/Betacom/fileToWrite.txt";
		
		List<String> records = readFile(filePath);
		for(String record : records) {
			System.out.println(record);
		}
		
		List<String> rWrite = new ArrayList<String>();
		rWrite.add("Write 1");
		rWrite.add("Write 2");
		rWrite.add("Write 3");
		rWrite.add("Write 4");
		rWrite.add("Write 5");
		rWrite.add("Write 6");
		rWrite.add("Write 7");
		rWrite.add("Write 8");
		rWrite.add("Write 9");
		
		System.out.println("Numero di righe scritte: " + writeFile(filePathOut, rWrite, false));
		
		return false;
	}

	private List<String> readFile(String path) {
		List<String> r = new ArrayList<String>();
		//try chiude il flusso in automatico
		try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
			String line = reader.readLine();
			while(line != null) {
				r.add(line);
				line = reader.readLine();
			}
		} catch (IOException e) {
			System.err.println(e.getMessage());
		}
		return r;
	}
	
	private int writeFile(String path, List<String> inp) {
		int num = 0;
		File f = new File(path);
		
		if(f.exists()) {
			System.out.println("il path: " + path + " già esiste");
			f.delete();
		}
		
		try(FileWriter o = new FileWriter(f)) {
			for(String rec : inp) {
				o.write(rec);
				o.write("\n");
				num++;
			}
		} catch (IOException e) {
			System.err.println(e.getMessage());
		}
		return num;
	}
	
	/*
	 * mode = true -> extend file
	 *      = false -> replace file
	 */
	private int writeFile(String path, List<String> inp, boolean mode) {
		int num = 0;
		
		try(FileWriter o = new FileWriter(path, mode)) {
			for(String rec : inp) {
				o.write(rec);
				o.write("\n");
				num++;
			}
		} catch (IOException e) {
			System.err.println(e.getMessage());
		}
		return num;
	}
	
}
