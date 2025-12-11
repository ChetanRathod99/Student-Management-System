package com.main.example.StudentManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class WelcomeFrame extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JButton addButton, viewButton, removeButton, updateButton, exitButton;
	
	public WelcomeFrame() {
		initializeComponents();
		setupLayout();
		setupEventHandlers();
	}
	
	private void initializeComponents() {
		setTitle("Student Management System - Welcome");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(500, 400);
		setLocationRelativeTo(null);
		setResizable(false);
		
		addButton = new JButton("Add Student");
		viewButton = new JButton("View Student");
		removeButton = new JButton("Remove Student");
		updateButton = new JButton("Update Student");
		exitButton = new JButton("Exit");
		
		// Style buttons
		Font buttonFont = new Font("Arial", Font.BOLD, 14);
		addButton.setFont(buttonFont);
		viewButton.setFont(buttonFont);
		removeButton.setFont(buttonFont);
		updateButton.setFont(buttonFont);
		exitButton.setFont(buttonFont);
		
		addButton.setPreferredSize(new Dimension(200, 50));
		viewButton.setPreferredSize(new Dimension(200, 50));
		removeButton.setPreferredSize(new Dimension(200, 50));
		updateButton.setPreferredSize(new Dimension(200, 50));
		exitButton.setPreferredSize(new Dimension(200, 50));
	}
	
	private void setupLayout() {
		setLayout(new BorderLayout());
		
		// Title Panel
		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(new Color(70, 130, 180));
		JLabel titleLabel = new JLabel("STUDENT MANAGEMENT SYSTEM");
		titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
		titleLabel.setForeground(Color.WHITE);
		titlePanel.add(titleLabel);
		titlePanel.setPreferredSize(new Dimension(500, 80));
		
		// Button Panel
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new GridBagLayout());
		buttonPanel.setBackground(new Color(245, 245, 245));
		GridBagConstraints gbc = new GridBagConstraints();
		gbc.insets = new Insets(10, 10, 10, 10);
		gbc.gridx = 0;
		gbc.gridy = 0;
		
		buttonPanel.add(addButton, gbc);
		gbc.gridy++;
		buttonPanel.add(viewButton, gbc);
		gbc.gridy++;
		buttonPanel.add(removeButton, gbc);
		gbc.gridy++;
		buttonPanel.add(updateButton, gbc);
		gbc.gridy++;
		buttonPanel.add(exitButton, gbc);
		
		add(titlePanel, BorderLayout.NORTH);
		add(buttonPanel, BorderLayout.CENTER);
	}
	
	private void setupEventHandlers() {
		addButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				new AddStudentFrame().setVisible(true);
			}
		});
		
		viewButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				new ViewStudentFrame().setVisible(true);
			}
		});
		
		removeButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				new RemoveStudentFrame().setVisible(true);
			}
		});
		
		updateButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				new UpdateStudentFrame().setVisible(true);
			}
		});
		
		exitButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				int option = JOptionPane.showConfirmDialog(
					WelcomeFrame.this,
					"Are you sure you want to exit?",
					"Exit Confirmation",
					JOptionPane.YES_NO_OPTION
				);
				if (option == JOptionPane.YES_OPTION) {
					JOptionPane.showMessageDialog(WelcomeFrame.this, "Thank you for using this application!");
					System.exit(0);
				}
			}
		});
	}
}

