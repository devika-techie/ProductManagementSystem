package com.kodnest.ProductManagementSystem1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;

public class AddUser extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField name;
	private JTextField age;
	private JPasswordField password;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddUser frame = new AddUser();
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
	public AddUser() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 255, 255));
		panel.setBounds(0, 0, 446, 23);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("ADD USER");
		lblNewLabel.setBounds(179, 0, 147, 23);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter User Name :");
		lblNewLabel_1.setBounds(34, 52, 103, 23);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Enter Password :");
		lblNewLabel_1_1.setBounds(34, 95, 103, 23);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Enter Age :");
		lblNewLabel_1_2.setBounds(34, 139, 103, 23);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Enter  Role :");
		lblNewLabel_1_3.setBounds(34, 172, 103, 23);
		contentPane.add(lblNewLabel_1_3);
		
		name = new JTextField();
		name.setBackground(new Color(0, 255, 255));
		name.setBounds(159, 53, 111, 21);
		contentPane.add(name);
		name.setColumns(10);
		
		age = new JTextField();
		age.setColumns(10);
		age.setBackground(Color.CYAN);
		age.setBounds(159, 141, 111, 21);
		contentPane.add(age);
		
		JComboBox<Role> role = new JComboBox<>(Role.values());
		role.setBackground(new Color(0, 255, 255));
		role.setBounds(159, 180, 111, 19);
		contentPane.add(role);
		
		JButton adduser = new JButton("Add User");
		adduser.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
				String userName = name.getText();
		        String password1 = new String(password.getPassword());
		        int age1 = Integer.parseInt(age.getText());
		        Role role1 = (Role) role.getSelectedItem();
		        
		        User user = new User(userName, password1, age1, role1);

                SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(User.class).buildSessionFactory();

                Session session = factory.openSession();
                Transaction tx = session.beginTransaction();

                session.persist(user);

                tx.commit();
                session.close();
                factory.close();

                JOptionPane.showMessageDialog(null, "User Added Successfully!");
                name.setText("");
                password.setText("");
                age.setText("");
                role.setSelectedIndex(0);
		        
				} catch(Exception e1) {
					e1.printStackTrace();
				}
			
			}
		});
		adduser.setBackground(new Color(0, 255, 255));
		adduser.setBounds(186, 222, 70, 20);
		contentPane.add(adduser);
		
		JButton back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UserDashBoard users = new UserDashBoard();
				users.setVisible(true);
				dispose();
			}
		});
		back.setBackground(Color.CYAN);
		back.setBounds(315, 222, 70, 20);
		contentPane.add(back);
		
		password = new JPasswordField();
		password.setBackground(new Color(0, 255, 255));
		password.setBounds(159, 97, 111, 21);
		contentPane.add(password);

	}
}
