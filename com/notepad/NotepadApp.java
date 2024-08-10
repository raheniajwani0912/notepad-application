package com.notepad;

import com.notepad.ui.NotepadFrame;
import javax.swing.JFrame;

public class NotepadApp{
	public static void main(String[] args){
		JFrame frame= new NotepadFrame();
		frame.setTitle("Notepad");
		frame.setSize(800,600);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);
	}
}