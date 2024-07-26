package com.notepad;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.*;
import java.awt.*;

public class NotepadApp{
	public static void main(String[] args){
		JFrame frame= new JFrame();
		frame.setTitle("Notepad");
		frame.setSize(800,600);
		frame.setLocationRelativeTo(null);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		frame.setLayout(new BorderLayout());
		frame.add(new JScrollPane(new JTextArea()),BorderLayout.CENTER);

		JMenuBar menuBar=new JMenuBar();
		JMenu fileMenu=new JMenu("File");
		JMenuItem openItem=new JMenuItem("Open");
		JMenuItem saveItem=new JMenuItem("Save");
		JMenuItem saveAsItem=new JMenuItem("Save As");
		fileMenu.add(openItem);
		fileMenu.add(saveItem);
		fileMenu.add(saveAsItem);
		menuBar.add(fileMenu);

		JMenu editMenu = new JMenu("Edit");
		JMenuItem cutItem=new JMenuItem("Cut");
		JMenuItem copyItem=new JMenuItem("Copy");
		JMenuItem pasteItem=new JMenuItem("Paste");
		JMenuItem undoItem=new JMenuItem("Undo");
		JMenuItem redoItem=new JMenuItem("Redo");
		JMenuItem findItem=new JMenuItem("Find");
		JMenuItem replaceItem=new JMenuItem("Replace");
		editMenu.add(cutItem);
		editMenu.add(copyItem);
		editMenu.add(pasteItem);
		editMenu.add(undoItem);
		editMenu.add(redoItem);
		editMenu.add(findItem);
		editMenu.add(replaceItem);
		menuBar.add(editMenu);

		JMenu settingsMenu=new JMenu("Settings");
		JMenuItem preferencesItem = new JMenuItem("Preferences");
		settingsMenu.add(preferencesItem);
		menuBar.add(settingsMenu);

		frame.setJMenuBar(menuBar);

		frame.setVisible(true);
	}
}