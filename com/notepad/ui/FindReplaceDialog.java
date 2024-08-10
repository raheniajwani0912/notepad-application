package com.notepad.ui;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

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

			 replaceButton.addActionListener(new ActionListener(){
				@Override
				public void actionPerformed(ActionEvent e){
					replace();
				}
			});
			replaceAllButton.addActionListener(new ActionListener(){
				@Override
				public void actionPerformed(ActionEvent e){
					replaceAll();
				}
			});
		}
		findButton.addActionListener(new ActionListener(){
				@Override
				public void actionPerformed(ActionEvent e){
					findNext();
				}
		});
		add(panel,BorderLayout.CENTER);
		add(buttonPanel,BorderLayout.SOUTH);
	}
	private void findNext(){
		String findText= this.findTextField.getText();
		String text= this.editorPanel.getTextArea().getText();
		int caretPosition = this.editorPanel.getTextArea().getCaretPosition();
		int searchIndex= text.indexOf(findText,caretPosition);
		if(searchIndex!=-1){
			this.editorPanel.getTextArea().setSelectionStart(searchIndex);
			this.editorPanel.getTextArea().setSelectionEnd(searchIndex + findText.length());

		} else{
			JOptionPane.showMessageDialog(this,"Text not found!");
		}
	}
	private void replace(){
		String findText= this.findTextField.getText();
		String replaceText= this.replaceTextField.getText();
		String selectedText = this.editorPanel.getTextArea().getSelectedText();
		if(selectedText != null && selectedText.equals(findText)){
			this.editorPanel.getTextArea().replaceSelection(replaceText);
		}
		this.findNext();
	}
	private void replaceAll(){
		String findText= this.findTextField.getText();
		String replaceText = this.replaceTextField.getText();
		String text=this.editorPanel.getTextArea().getText();
		text= text.replace(findText,replaceText);
		this.editorPanel.getTextArea().setText(text);
		JOptionPane.showMessageDialog(this,"All occurenece have been replaced!");
	}


}