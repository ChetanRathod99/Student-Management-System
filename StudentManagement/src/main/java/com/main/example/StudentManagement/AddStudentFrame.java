package com.main.example.StudentManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class AddStudentFrame extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JTextField nameField, marksField, ageField, passwordField;
	private JButton addButton, clearButton, backButton;
	private SessionFactory factory;
	
	public AddStudentFrame() {
		factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		initializeComponents();
		setupLayout();
		setupEventHandlers();
	}
	
	private void initializeComponents() {
		setTitle("Add Student");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(450, 400);
		setLocationRelativeTo(null);
		setResizable(false);
		
		nameField = new JTextField(20);
		marksField = new JTextField(20);
		ageField = new JTextField(20);
		passwordField = new JPasswordField(20);
		
		addButton = new JButton("Add Student");
		clearButton = new JButton("Clear");
		backButton = new JButton("Back");
		
		Font buttonFont = new Font("Arial", Font.BOLD, 12);
		addButton.setFont(buttonFont);
		clearButton.setFont(buttonFont);
		backButton.setFont(buttonFont);
	}
	
	private void setupLayout() {
		setLayout(new BorderLayout());
		
		// Title Panel
		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(new Color(70, 130, 180));
		JLabel titleLabel = new JLabel("ADD NEW STUDENT");
		titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		titleLabel.setForeground(Color.WHITE);
		titlePanel.add(titleLabel);
		titlePanel.setPreferredSize(new Dimension(450, 60));
		
		// Form Panel
		JPanel formPanel = new JPanel();
		formPanel.setLayout(new GridBagLayout());
		formPanel.setBackground(Color.WHITE);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		gbc.anchor = GridBagConstraints.WEST;
		
		// Name
		gbc.gridx = 0; gbc.gridy = 0;
		formPanel.add(new JLabel("Name:"), gbc);
		gbc.gridx = 1;
		formPanel.add(nameField, gbc);
		
		// Marks
		gbc.gridx = 0; gbc.gridy = 1;
		formPanel.add(new JLabel("Marks:"), gbc);
		gbc.gridx = 1;
		formPanel.add(marksField, gbc);
		
		// Age
		gbc.gridx = 0; gbc.gridy = 2;
		formPanel.add(new JLabel("Age:"), gbc);
		gbc.gridx = 1;
		formPanel.add(ageField, gbc);
		
		// Password
		gbc.gridx = 0; gbc.gridy = 3;
		formPanel.add(new JLabel("Password:"), gbc);
		gbc.gridx = 1;
		formPanel.add(passwordField, gbc);
		
		// Button Panel
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(new Color(245, 245, 245));
		buttonPanel.add(addButton);
		buttonPanel.add(clearButton);
		buttonPanel.add(backButton);
		
		add(titlePanel, BorderLayout.NORTH);
		add(formPanel, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
	}
	
	private void setupEventHandlers() {
		addButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String name = nameField.getText().trim();
					String marksStr = marksField.getText().trim();
					String ageStr = ageField.getText().trim();
					String password = passwordField.getText().trim();
					
					if (name.isEmpty() || marksStr.isEmpty() || ageStr.isEmpty() || password.isEmpty()) {
						JOptionPane.showMessageDialog(AddStudentFrame.this, 
							"Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					int marks = Integer.parseInt(marksStr);
					int age = Integer.parseInt(ageStr);
					
					Session session = factory.openSession();
					Transaction transaction = session.beginTransaction();
					
					Student student = new Student(name, marks, age, password);
					session.persist(student);
					
					transaction.commit();
					session.close();
					
					JOptionPane.showMessageDialog(AddStudentFrame.this, 
						"Student added successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
					clearFields();
					
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(AddStudentFrame.this, 
						"Please enter valid numbers for marks and age!", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(AddStudentFrame.this, 
						"Error adding student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
	
	private void clearFields() {
		nameField.setText("");
		marksField.setText("");
		ageField.setText("");
		passwordField.setText("");
	}
}


