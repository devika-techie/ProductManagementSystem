package com.kodnest.ProductManagementSystem1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JPasswordField;

public class Login extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField name;
	private JPasswordField password;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Login frame = new Login();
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
	public Login() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 255, 204));
		panel.setBounds(0, 0, 346, 30);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Login");
		lblNewLabel.setBounds(133, 0, 111, 25);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter User Name :");
		lblNewLabel_1.setBackground(new Color(0, 255, 153));
		lblNewLabel_1.setBounds(10, 70, 102, 24);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Enter Password :");
		lblNewLabel_1_1.setBackground(new Color(0, 255, 153));
		lblNewLabel_1_1.setBounds(10, 112, 102, 24);
		contentPane.add(lblNewLabel_1_1);
		
		name = new JTextField();
		name.setBackground(new Color(0, 255, 204));
		name.setBounds(122, 72, 130, 21);
		contentPane.add(name);
		name.setColumns(10);
		
		JButton login = new JButton("Login");
		login.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				String username = name.getText();
				String pwd = new String(password.getPassword());
				
				LoginService service = new LoginService();
				User user = service.login(username, pwd);
				
				if (user != null) {
					JOptionPane.showMessageDialog(null, "Login Successful");
					dispose();
					
					if (user.getRole() == Role.ADMIN) {
						new UserDashBoard().setVisible(true);
						dispose();
					} else {
						new ProductDashboard().setVisible(true);
						dispose();
					}
					
				} else {
					JOptionPane.showMessageDialog(null, "Invalid Username or Password");
					
				}
			}
		});
		login.setBackground(new Color(0, 255, 204));
		login.setBounds(58, 170, 71, 21);
		contentPane.add(login);
		
		JButton back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Index index = new Index();
				index.setVisible(true);
				dispose();
			}
		});
		back.setBackground(new Color(0, 255, 204));
		back.setBounds(229, 170, 71, 21);
		contentPane.add(back);
		
		password = new JPasswordField();
		password.setBackground(new Color(0, 255, 204));
		password.setBounds(122, 113, 130, 21);
		contentPane.add(password);

	}
}
