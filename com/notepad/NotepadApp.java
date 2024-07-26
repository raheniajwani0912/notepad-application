package com.notepad;

import com.notepad.ui.NotepadFrame;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.*;
import java.awt.*;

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