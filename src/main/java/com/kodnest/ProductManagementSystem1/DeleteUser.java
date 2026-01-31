package com.kodnest.ProductManagementSystem1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class DeleteUser extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField id;
	private JButton delete;
	private JButton back;
	private JLabel lblNewLabel_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeleteUser frame = new DeleteUser();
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
	public DeleteUser() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 255, 255));
		panel.setBounds(0, 0, 436, 22);
		contentPane.add(panel);
		panel.setLayout(null);
		
		lblNewLabel_1 = new JLabel("DELETE USER");
		lblNewLabel_1.setBounds(175, 5, 98, 13);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel = new JLabel("Enter User ID :");
		lblNewLabel.setBounds(35, 75, 96, 22);
		contentPane.add(lblNewLabel);
		
		id = new JTextField();
		id.setBackground(new Color(0, 255, 255));
		id.setBounds(141, 76, 124, 22);
		contentPane.add(id);
		id.setColumns(10);
		
		delete = new JButton("Delete");
		delete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
				int userId = Integer.parseInt(id.getText());
				SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(User.class).buildSessionFactory();
				Session session = factory.openSession();
				Transaction transaction = session.beginTransaction();
				User user = session.get(User.class, userId);
				
				if (user != null) {
					session.remove(user);
					transaction.commit();
					JOptionPane.showMessageDialog(null, "User deleted successfully!");
				} else {
					 JOptionPane.showMessageDialog(null, "User not found!");
				}
				session.close();
				factory.close();
				
				
				} catch(Exception e1) {
					e1.printStackTrace();
				}
			}
		});
		delete.setBackground(new Color(0, 255, 255));
		delete.setBounds(111, 138, 73, 22);
		contentPane.add(delete);
		
		back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UserDashBoard users = new UserDashBoard();
				users.setVisible(true);
				dispose();
			}
		});
		back.setBackground(Color.CYAN);
		back.setBounds(233, 138, 73, 22);
		contentPane.add(back);

	}

}
