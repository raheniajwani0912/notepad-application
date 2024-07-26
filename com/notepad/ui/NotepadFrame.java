package com.notepad.ui;

import javax.swing.*;
import java.awt.*;

public class NotepadFrame extends JFrame{
	private EditorPanel editorPanel;

	public NotepadFrame(){
		this.editorPanel=new EditorPanel();
		add(editorPanel,BorderLayout.CENTER);

		JMenuBar menuBar = new MenuBar();
		setJMenuBar(menuBar);
	}
}