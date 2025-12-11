package com.main.example.StudentManagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ViewStudentFrame extends JFrame {
	
	private static final long serialVersionUID = 1L;
	private JTextField idField;
	private JTextArea resultArea;
	private JButton viewButton, clearButton, backButton;
	private SessionFactory factory;
	
	public ViewStudentFrame() {
		factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
		initializeComponents();
		setupLayout();
		setupEventHandlers();
	}
	
	private void initializeComponents() {
		setTitle("View Student");
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setSize(500, 400);
		setLocationRelativeTo(null);
		setResizable(false);
		
		idField = new JTextField(20);
		resultArea = new JTextArea(10, 30);
		resultArea.setEditable(false);
		resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
		resultArea.setBackground(new Color(250, 250, 250));
		
		viewButton = new JButton("View Student");
		clearButton = new JButton("Clear");
		backButton = new JButton("Back");
		
		Font buttonFont = new Font("Arial", Font.BOLD, 12);
		viewButton.setFont(buttonFont);
		clearButton.setFont(buttonFont);
		backButton.setFont(buttonFont);
	}
	
	private void setupLayout() {
		setLayout(new BorderLayout());
		
		// Title Panel
		JPanel titlePanel = new JPanel();
		titlePanel.setBackground(new Color(70, 130, 180));
		JLabel titleLabel = new JLabel("VIEW STUDENT");
		titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
		titleLabel.setForeground(Color.WHITE);
		titlePanel.add(titleLabel);
		titlePanel.setPreferredSize(new Dimension(500, 60));
		
		// Input Panel
		JPanel inputPanel = new JPanel();
		inputPanel.setBackground(Color.WHITE);
		inputPanel.add(new JLabel("Student ID:"));
		inputPanel.add(idField);
		inputPanel.add(viewButton);
		
		// Result Panel
		JPanel resultPanel = new JPanel();
		resultPanel.setLayout(new BorderLayout());
		resultPanel.setBackground(Color.WHITE);
		resultPanel.setBorder(BorderFactory.createTitledBorder("Student Details"));
		resultPanel.add(new JScrollPane(resultArea), BorderLayout.CENTER);
		
		// Button Panel
		JPanel buttonPanel = new JPanel();
		buttonPanel.setBackground(new Color(245, 245, 245));
		buttonPanel.add(clearButton);
		buttonPanel.add(backButton);
		
		add(titlePanel, BorderLayout.NORTH);
		add(inputPanel, BorderLayout.CENTER);
		add(resultPanel, BorderLayout.CENTER);
		add(buttonPanel, BorderLayout.SOUTH);
		
		// Adjust layout
		JPanel centerPanel = new JPanel(new BorderLayout());
		centerPanel.add(inputPanel, BorderLayout.NORTH);
		centerPanel.add(resultPanel, BorderLayout.CENTER);
		add(centerPanel, BorderLayout.CENTER);
	}
	
	private void setupEventHandlers() {
		viewButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				try {
					String idStr = idField.getText().trim();
					
					if (idStr.isEmpty()) {
						JOptionPane.showMessageDialog(ViewStudentFrame.this, 
							"Please enter student ID!", "Error", JOptionPane.ERROR_MESSAGE);
						return;
					}
					
					int id = Integer.parseInt(idStr);
					
					Session session = factory.openSession();
					Transaction transaction = session.beginTransaction();
					
					Student obj = session.get(Student.class, id);
					
					if (obj != null) {
						resultArea.setText(obj.toString());
					} else {
						resultArea.setText("");
						JOptionPane.showMessageDialog(ViewStudentFrame.this, 
							"Student with id " + id + " does not exist!", "Not Found", JOptionPane.WARNING_MESSAGE);
					}
					
					transaction.commit();
					session.close();
					
				} catch (NumberFormatException ex) {
					JOptionPane.showMessageDialog(ViewStudentFrame.this, 
						"Please enter a valid student ID!", "Error", JOptionPane.ERROR_MESSAGE);
				} catch (Exception ex) {
					JOptionPane.showMessageDialog(ViewStudentFrame.this, 
						"Error viewing student: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
					ex.printStackTrace();
				}
			}
		});
		
		clearButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				idField.setText("");
				resultArea.setText("");
			}
		});
		
		backButton.addActionListener(new ActionListener() {
			@Override
			public void actionPerformed(ActionEvent e) {
				dispose();
			}
		});
	}
}


