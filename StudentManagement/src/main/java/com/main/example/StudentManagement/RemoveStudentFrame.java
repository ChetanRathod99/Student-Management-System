package com.main.example.StudentManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class RemoveStudentFrame extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JTextField idField;
	private JTextArea previewArea;
	private JButton removeButton, clearButton, backButton;
	private SessionFactory factory;
	
	public RemoveStudentFrame() {
		factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		initializeComponents();
		setupLayout();
		setupEventHandlers();
	}
	
	private void initializeComponents() {
		setTitle("Remove Student");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(500, 400);
		setLocationRelativeTo(null);
		setResizable(false);
		
		idField = new JTextField(20);
		previewArea = new JTextArea(10, 30);
		previewArea.setEditable(false);
		previewArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		previewArea.setBackground(new Color(250, 250, 250));
		
		removeButton = new JButton("Remove Student");
		removeButton.setForeground(Color.RED);
		clearButton = new JButton("Clear");
		backButton = new JButton("Back");
		
		Font buttonFont = new Font("Arial", Font.BOLD, 12);
		removeButton.setFont(buttonFont);
		clearButton.setFont(buttonFont);
		backButton.setFont(buttonFont);
	}
	
	private void setupLayout() {
		setLayout(new BorderLayout());
		
		// Title Panel
		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(new Color(220, 20, 60));
		JLabel titleLabel = new JLabel("REMOVE STUDENT");
		titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		titleLabel.setForeground(Color.WHITE);
		titlePanel.add(titleLabel);
		titlePanel.setPreferredSize(new Dimension(500, 60));
		
		// Input Panel
		JPanel inputPanel = new JPanel();
		inputPanel.setBackground(Color.WHITE);
		inputPanel.add(new JLabel("Student ID:"));
		inputPanel.add(idField);
		
		// Preview Panel
		JPanel previewPanel = new JPanel();
		previewPanel.setLayout(new BorderLayout());
		previewPanel.setBackground(Color.WHITE);
		previewPanel.setBorder(BorderFactory.createTitledBorder("Student to be Removed"));
		previewPanel.add(new JScrollPane(previewArea), BorderLayout.CENTER);
		
		// Button Panel
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(new Color(245, 245, 245));
		buttonPanel.add(removeButton);
		buttonPanel.add(clearButton);
		buttonPanel.add(backButton);
		
		// Center Panel
		JPanel centerPanel = new JPanel(new BorderLayout());
		centerPanel.add(inputPanel, BorderLayout.NORTH);
		centerPanel.add(previewPanel, BorderLayout.CENTER);
		
		add(titlePanel, BorderLayout.NORTH);
		add(centerPanel, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
	}
	
	private void setupEventHandlers() {
		idField.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				loadStudentPreview();
			}
		});
		
		removeButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String idStr = idField.getText().trim();
					
					if (idStr.isEmpty()) {
						JOptionPane.showMessageDialog(RemoveStudentFrame.this, 
							"Please enter student ID!", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					int id = Integer.parseInt(idStr);
					
					Session session = factory.openSession();
					Transaction transaction = session.beginTransaction();
					
					Student obj = session.get(Student.class, id);
					
					if (obj != null) {
						int confirm = JOptionPane.showConfirmDialog(
							RemoveStudentFrame.this,
							"Are you sure you want to remove this student?\n\n" + obj.toString(),
							"Confirm Removal",
							JOptionPane.YES_NO_OPTION,
							JOptionPane.WARNING_MESSAGE
						);
						
						if (confirm == JOptionPane.YES_OPTION) {
							session.remove(obj);
							transaction.commit();
							JOptionPane.showMessageDialog(RemoveStudentFrame.this, 
								"Student removed successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
							clearFields();
						} else {
							transaction.rollback();
						}
					} else {
						JOptionPane.showMessageDialog(RemoveStudentFrame.this, 
							"Student with id " + id + " does not exist!", "Not Found", JOptionPane.WARNING_MESSAGE);
					}
					
					session.close();
					
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(RemoveStudentFrame.this, 
						"Please enter a valid student ID!", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(RemoveStudentFrame.this, 
						"Error removing student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
					ex.printStackTrace();
				}
			}
		});
		
		clearButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				clearFields();
			}
		});
		
		backButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
	}
	
	private void loadStudentPreview() {
		try {
			String idStr = idField.getText().trim();
			if (idStr.isEmpty()) {
				previewArea.setText("");
				return;
			}
			
			int id = Integer.parseInt(idStr);
			Session session = factory.openSession();
			Student obj = session.get(Student.class, id);
			
			if (obj != null) {
				previewArea.setText(obj.toString());
			} else {
				previewArea.setText("Student not found!");
			}
			
			session.close();
		} catch (Exception ex) {
			previewArea.setText("Error loading student details.");
		}
	}
	
	private void clearFields() {
		idField.setText("");
		previewArea.setText("");
	}
}


