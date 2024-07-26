package com.notepad.ui;

import javax.swing.*;

public class MenuBar extends JMenuBar{
	public MenuBar(){
		this.createOpenMenu();
		this.createEditMenu();
		this.createSettingsMenu();
	}
	private void createOpenMenu(){
		JMenu fileMenu=new JMenu("File");
		JMenuItem openItem=new JMenuItem("Open");
		JMenuItem saveItem=new JMenuItem("Save");
		JMenuItem saveAsItem=new JMenuItem("Save As");
		fileMenu.add(openItem);
		fileMenu.add(saveItem);
		fileMenu.add(saveAsItem);
		add(fileMenu);
	}
	private void createEditMenu(){
		JMenu editMenu=new JMenu("Edit");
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
		add(editMenu);
	}
	private void createSettingsMenu(){
		JMenu settingsMenu=new JMenu("Settings");
		JMenuItem preferencesItem = new JMenuItem("Preferences");
		settingsMenu.add(preferencesItem);
		add(settingsMenu);

	}
}