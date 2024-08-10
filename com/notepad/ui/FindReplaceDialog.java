package com.notepad.ui;
import java.awt.*;
import javax.swing.*;

public class FindReplaceDialog extends JDialog{
	private EditorPanel editorPanel;
	private JTextField findTextField;
	private JTextField replaceTextField;

	public FindReplaceDialog(EditorPanel editorPanel,boolean withReplace){
		this.editorPanel = editorPanel;
		JPanel panel=new JPanel();
		panel.setLayout(new GridLayout(withReplace? 2 : 1,2));

		setTitle(withReplace ? "Find & Replace" : "Find");
		setSize(300,150);
		setLayout(new BorderLayout());
		setLocationRelativeTo(null);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);

		JLabel findLabel=new JLabel("Find");
		findTextField = new JTextField();

		panel.add(findLabel);
		panel.add(findTextField);


		if(withReplace){
			setTitle("Find And Replace");

			JLabel replaceLabel = new JLabel("Replace");
			replaceTextField = new JTextField();

			panel.add(replaceLabel);
			panel.add(replaceTextField);
		}

		JPanel buttonPanel=new JPanel();
		JButton findButton = new JButton("Find Next");
		buttonPanel.add(findButton);
		JButton replaceButton;
		JButton replaceAllButton;

		if(withReplace){
			 replaceButton = new JButton("Replace");
			 replaceAllButton = new JButton("Replace All");

			 buttonPanel.add(replaceButton);
			 buttonPanel.add(replaceAllButton);
		}
		add(panel,BorderLayout.CENTER);
		add(buttonPanel,BorderLayout.SOUTH);
	}


}