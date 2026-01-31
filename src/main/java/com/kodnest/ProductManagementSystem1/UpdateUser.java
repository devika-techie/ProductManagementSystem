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
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class UpdateUser extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField id;
	private JTextField name;
	private JTextField age;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateUser frame = new UpdateUser();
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
	public UpdateUser() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 255, 255));
		panel.setBounds(0, 0, 436, 22);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("UPDATE USER");
		lblNewLabel.setBounds(158, 0, 133, 23);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("User ID :");
		lblNewLabel_1.setBounds(34, 43, 116, 22);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("User Name :");
		lblNewLabel_1_1.setBounds(34, 85, 116, 22);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Age :");
		lblNewLabel_1_2.setBounds(34, 133, 116, 22);
		contentPane.add(lblNewLabel_1_2);
		
		
		JLabel lblNewLabel_1_3 = new JLabel("Role :");
		lblNewLabel_1_3.setBounds(34, 185, 116, 22);
		contentPane.add(lblNewLabel_1_3);
		
		id = new JTextField();
		id.setBackground(new Color(0, 255, 255));
		id.setBounds(142, 44, 132, 22);
		contentPane.add(id);
		id.setColumns(10);
		
		name = new JTextField();
		name.setColumns(10);
		name.setBackground(Color.CYAN);
		name.setBounds(142, 87, 132, 22);
		contentPane.add(name);
		
		age = new JTextField();
		age.setColumns(10);
		age.setBackground(Color.CYAN);
		age.setBounds(142, 135, 132, 22);
		contentPane.add(age);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBackground(new Color(0, 255, 255));
		comboBox.setBounds(141, 177, 133, 22);
		contentPane.add(comboBox);
		for (Role r : Role.values()) {
		    comboBox.addItem(r);
		}
		
		JButton update = new JButton("UPDATE");
		update.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				  try {
		                int userId = Integer.parseInt(id.getText());
		                String userName = name.getText();
		                int age1 = Integer.parseInt(age.getText());
		                Role role1 = (Role) comboBox.getSelectedItem();

		                SessionFactory factory = new Configuration()
		                        .configure("hibernate.cfg.xml")
		                        .addAnnotatedClass(User.class)
		                        .buildSessionFactory();
		                Session session = factory.openSession();
		                Transaction tx = session.beginTransaction();

		                User user = session.get(User.class, userId);
		                if (user != null) {
		                    user.setUsername(userName);
		                    user.setAge(age1);
		                    user.setRole(role1);

		                    session.persist(user);
		                    tx.commit();
		                    JOptionPane.showMessageDialog(null, "User updated successfully!");
		                } else {
		                    JOptionPane.showMessageDialog(null, "User not found!");
		                }

		                session.close();
		                factory.close();
		            } catch (Exception ex) {
		                ex.printStackTrace();
		            }
			}
		});
		update.setBackground(new Color(0, 255, 255));
		update.setBounds(121, 219, 74, 20);
		contentPane.add(update);
		
		JButton back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UserDashBoard users = new UserDashBoard();
				users.setVisible(true);
				dispose();
			}
		});
		back.setBackground(Color.CYAN);
		back.setBounds(254, 219, 74, 20);
		contentPane.add(back);
		
		JButton fetch = new JButton("Fetch");
		fetch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 try {
				        int userId = Integer.parseInt(id.getText());

				        SessionFactory factory = new Configuration()
				                .configure("hibernate.cfg.xml").addAnnotatedClass(User.class).buildSessionFactory();
				        Session session = factory.openSession();

				        User user = session.get(User.class, userId);
				        if (user != null) {
				            name.setText(user.getUsername());
				            age.setText(String.valueOf(user.getAge()));
				            comboBox.setSelectedItem(user.getRole()); // Set role
				        } else {
				            JOptionPane.showMessageDialog(null, "User not found!");
				        }

				        session.close();
				        factory.close();
				    } catch (Exception ex) {
				        ex.printStackTrace();
				    }
			}
		});
		fetch.setBackground(Color.CYAN);
		fetch.setBounds(332, 44, 74, 20);
		contentPane.add(fetch);

	}

}
