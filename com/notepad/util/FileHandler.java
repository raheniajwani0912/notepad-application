package com.notepad.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileHandler{
	public void saveFile(File file,String content){
		try{
			FileOutputStream fileOutputStream = new FileOutputStream(file);
			fileOutputStream.write(content.getBytes());
			fileOutputStream.close();

		}catch(FileNotFoundException e){
			e.printStackTrace();
		}catch(IOException e){
			e.printStackTrace();
		}
	}
	public String openFile(File file){
		try{
			StringBuffer text=new StringBuffer();
			FileInputStream fileInputStream = new FileInputStream(file);
			int character;
			while((character = fileInputStream.read())!=1){
				text.append((char)character);
			}
			fileInputStream.close();
			return text.toString();
		}catch(FileNotFoundException e){
			e.printStackTrace();
		}catch(IOException e){
			e.printStackTrace();
		}
		return null;
	}
}