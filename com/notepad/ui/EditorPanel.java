package com.notepad.ui;

import javax.swing.*;
import java.awt.*;

public class EditorPanel extends JPanel{
	private JTextArea textArea;

	public EditorPanel(){
		setLayout(new BorderLayout());
		textArea = new JTextArea();
		add(new JScrollPane(new JTextArea()),BorderLayout.CENTER);
	}
	public JTextArea getTextArea(){
		return this.textArea;
	}
}