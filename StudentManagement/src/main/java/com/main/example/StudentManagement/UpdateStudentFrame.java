package com.main.example.StudentManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateStudentFrame extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JTextField idField, nameField, passwordField;
	private JTextArea currentInfoArea;
	private JButton loadButton, updateButton, clearButton, backButton;
	private SessionFactory factory;
	private Student currentStudent;
	
	public UpdateStudentFrame() {
		factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		initializeComponents();
		setupLayout();
		setupEventHandlers();
	}
	
	private void initializeComponents() {
		setTitle("Update Student");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(550, 500);
		setLocationRelativeTo(null);
		setResizable(false);
		
		idField = new JTextField(20);
		nameField = new JTextField(20);
		passwordField = new JPasswordField(20);
		currentInfoArea = new JTextArea(8, 30);
		currentInfoArea.setEditable(false);
		currentInfoArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		currentInfoArea.setBackground(new Color(250, 250, 250));
		
		loadButton = new JButton("Load Student");
		updateButton = new JButton("Update Student");
		clearButton = new JButton("Clear");
		backButton = new JButton("Back");
		
		Font buttonFont = new Font("Arial", Font.BOLD, 12);
		loadButton.setFont(buttonFont);
		updateButton.setFont(buttonFont);
		clearButton.setFont(buttonFont);
		backButton.setFont(buttonFont);
		
		nameField.setEnabled(false);
		passwordField.setEnabled(false);
		updateButton.setEnabled(false);
	}
	
	private void setupLayout() {
		setLayout(new BorderLayout());
		
		// Title Panel
		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(new Color(255, 140, 0));
		JLabel titleLabel = new JLabel("UPDATE STUDENT");
		titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		titleLabel.setForeground(Color.WHITE);
		titlePanel.add(titleLabel);
		titlePanel.setPreferredSize(new Dimension(550, 60));
		
		// Main Panel
		JPanel mainPanel = new JPanel();
		mainPanel.setLayout(new GridBagLayout());
		mainPanel.setBackground(Color.WHITE);
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		gbc.anchor = GridBagConstraints.WEST;
		
		// ID Input
		gbc.gridx = 0; gbc.gridy = 0;
		mainPanel.add(new JLabel("Student ID:"), gbc);
		gbc.gridx = 1;
		mainPanel.add(idField, gbc);
		gbc.gridx = 2;
		mainPanel.add(loadButton, gbc);
		
		// Current Info Area
		gbc.gridx = 0; gbc.gridy = 1;
		gbc.gridwidth = 3;
		gbc.fill = GridBagConstraints.BOTH;
		JPanel infoPanel = new JPanel(new BorderLayout());
		infoPanel.setBorder(BorderFactory.createTitledBorder("Current Student Information"));
		infoPanel.add(new JScrollPane(currentInfoArea), BorderLayout.CENTER);
		mainPanel.add(infoPanel, gbc);
		
		// Name Field
		gbc.gridx = 0; gbc.gridy = 2;
		gbc.gridwidth = 1;
		gbc.fill = GridBagConstraints.NONE;
		mainPanel.add(new JLabel("New Name:"), gbc);
		gbc.gridx = 1;
		gbc.gridwidth = 2;
		mainPanel.add(nameField, gbc);
		
		// Password Field
		gbc.gridx = 0; gbc.gridy = 3;
		gbc.gridwidth = 1;
		mainPanel.add(new JLabel("New Password:"), gbc);
		gbc.gridx = 1;
		gbc.gridwidth = 2;
		mainPanel.add(passwordField, gbc);
		
		// Button Panel
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(new Color(245, 245, 245));
		buttonPanel.add(updateButton);
		buttonPanel.add(clearButton);
		buttonPanel.add(backButton);
		
		add(titlePanel, BorderLayout.NORTH);
		add(mainPanel, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
	}
	
	private void setupEventHandlers() {
		loadButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String idStr = idField.getText().trim();
					
					if (idStr.isEmpty()) {
						JOptionPane.showMessageDialog(UpdateStudentFrame.this, 
							"Please enter student ID!", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					int id = Integer.parseInt(idStr);
					
					Session session = factory.openSession();
					currentStudent = session.get(Student.class, id);
					
					if (currentStudent != null) {
						currentInfoArea.setText(currentStudent.toString());
						nameField.setText(currentStudent.getName());
						passwordField.setText(currentStudent.getPassword());
						nameField.setEnabled(true);
						passwordField.setEnabled(true);
						updateButton.setEnabled(true);
					} else {
						currentInfoArea.setText("Student not found!");
						nameField.setEnabled(false);
						passwordField.setEnabled(false);
						updateButton.setEnabled(false);
						JOptionPane.showMessageDialog(UpdateStudentFrame.this, 
							"Student with id " + id + " does not exist!", "Not Found", JOptionPane.WARNING_MESSAGE);
					}
					
					session.close();
					
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(UpdateStudentFrame.this, 
						"Please enter a valid student ID!", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(UpdateStudentFrame.this, 
						"Error loading student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
					ex.printStackTrace();
				}
			}
		});
		
		updateButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					if (currentStudent == null) {
						JOptionPane.showMessageDialog(UpdateStudentFrame.this, 
							"Please load a student first!", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					String name = nameField.getText().trim();
					String password = passwordField.getText().trim();
					
					if (name.isEmpty() || password.isEmpty()) {
						JOptionPane.showMessageDialog(UpdateStudentFrame.this, 
							"Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					Session session = factory.openSession();
					Transaction transaction = session.beginTransaction();
					
					// Reload student to get latest state
					Student obj = session.get(Student.class, currentStudent.getId());
					
					if (obj != null) {
						obj.setName(name);
						obj.setPassword(password);
						session.merge(obj);
						
						transaction.commit();
						JOptionPane.showMessageDialog(UpdateStudentFrame.this, 
							"Student updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
						
						// Refresh display
						currentInfoArea.setText(obj.toString());
						currentStudent = obj;
					} else {
						transaction.rollback();
						JOptionPane.showMessageDialog(UpdateStudentFrame.this, 
							"Student no longer exists!", "Error", JOptionPane.ERROR_MESSAGE);
					}
					
					session.close();
					
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(UpdateStudentFrame.this, 
						"Error updating student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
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
		idField.setText("");
		nameField.setText("");
		passwordField.setText("");
		currentInfoArea.setText("");
		nameField.setEnabled(false);
		passwordField.setEnabled(false);
		updateButton.setEnabled(false);
		currentStudent = null;
	}
}


