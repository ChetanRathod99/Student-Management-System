package com.main.example.StudentManagement;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
	
	public static void main(String[] args) {
		// Use SwingUtilities.invokeLater to ensure thread safety
		SwingUtilities.invokeLater(new Runnable() {
			@Override
			public void run() {
				try {
					// Set look and feel to system default
					UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
				} catch (Exception e) {
					e.printStackTrace();
				}
				
				// Create and show welcome frame
				WelcomeFrame welcomeFrame = new WelcomeFrame();
				welcomeFrame.setVisible(true);
			}
		});
	}
}

