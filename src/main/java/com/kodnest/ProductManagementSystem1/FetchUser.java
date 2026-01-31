package com.kodnest.ProductManagementSystem1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;

public class FetchUser extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTable table;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FetchUser frame = new FetchUser();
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
	public FetchUser() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 255, 255));
		panel.setBounds(0, 0, 436, 25);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("VIEW USER");
		lblNewLabel.setBounds(160, 0, 158, 25);
		panel.add(lblNewLabel);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(29, 63, 380, 152);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setBackground(new Color(0, 255, 255));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"uid", "username", "age", "role"
			}
		));
		scrollPane.setColumnHeaderView(table);
		
		JButton back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UserDashBoard users = new UserDashBoard();
				users.setVisible(true);
				dispose();
			}
		});
		back.setBackground(new Color(0, 255, 255));
		back.setBounds(292, 233, 72, 20);
		contentPane.add(back);
		
		loadUsers();

	}
	   private void loadUsers() {
	        try {
	            SessionFactory factory = new Configuration()
	                    .configure("hibernate.cfg.xml")
	                    .addAnnotatedClass(User.class)
	                    .buildSessionFactory();

	            Session session = factory.openSession();

	            List<User> users = session.createQuery("from User", User.class).list();
	            DefaultTableModel model = (DefaultTableModel) table.getModel();

	            for (User user : users) {
	                model.addRow(new Object[] {
	                    user.getUid(),
	                    user.getUsername(),
	                    user.getAge(),
	                    user.getRole()
	                });
	            }

	            session.close();
	            factory.close();
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	   }
}
