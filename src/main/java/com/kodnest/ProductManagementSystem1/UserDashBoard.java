package com.kodnest.ProductManagementSystem1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class UserDashBoard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UserDashBoard frame = new UserDashBoard();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public UserDashBoard() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(205, 92, 92));
		panel.setBounds(0, 0, 436, 21);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("USER MANAGEMENT SYSTEM");
		lblNewLabel.setBounds(126, 0, 168, 22);
		panel.add(lblNewLabel);
		
		JButton add = new JButton("ADD USER");
		add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AddUser add = new AddUser();
				add.setVisible(true);
				dispose();
			}
		});
		add.setBackground(new Color(205, 92, 92));
		add.setBounds(121, 53, 144, 21);
		contentPane.add(add);
		
		JButton fetch = new JButton("VIEW USER");
		fetch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FetchUser fetch = new FetchUser();
				fetch.setVisible(true);
				dispose();
			}
		});
		fetch.setBackground(new Color(205, 92, 92));
		fetch.setBounds(121, 94, 144, 21);
		contentPane.add(fetch);
		
		JButton btnUpdateUser = new JButton("UPDATE USER");
		btnUpdateUser.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UpdateUser update = new UpdateUser();
				update.setVisible(true);
				dispose();
			}
		});
		btnUpdateUser.setBackground(new Color(205, 92, 92));
		btnUpdateUser.setBounds(121, 142, 144, 21);
		contentPane.add(btnUpdateUser);
		
		JButton delete = new JButton("DELETE USER");
		delete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DeleteUser delete = new DeleteUser();
				delete.setVisible(true);
				dispose();
			}
		});
		delete.setBackground(new Color(205, 92, 92));
		delete.setBounds(121, 193, 144, 21);
		contentPane.add(delete);
		
		JButton back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Login login = new Login();
				login.setVisible(true);
				dispose();
			}
		});
		back.setBackground(new Color(205, 92, 92));
		back.setBounds(313, 219, 64, 21);
		contentPane.add(back);

	}
}
