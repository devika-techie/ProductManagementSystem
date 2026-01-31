package com.kodnest.ProductManagementSystem1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ProductDashboard extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ProductDashboard frame = new ProductDashboard();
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
	public ProductDashboard() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBackground(Color.WHITE);
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(153, 102, 102));
		panel.setBounds(0, 0, 436, 26);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("PRODUCT MANAGEMENT SYSTEM");
		lblNewLabel.setBounds(109, 0, 218, 26);
		panel.add(lblNewLabel);
		
		JButton add = new JButton("ADD PRODUCT");
		add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				AddProduct add = new AddProduct();
				add.setVisible(true);
				dispose();
			}
		});
		add.setBackground(new Color(153, 102, 102));
		add.setBounds(108, 48, 152, 31);
		contentPane.add(add);
		
		JButton fetch = new JButton(" VIEW PRODUCT");
		fetch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FetchProduct fetch = new FetchProduct();
				fetch.setVisible(true);
				dispose();
			}
		});
		fetch.setBackground(new Color(153, 102, 102));
		fetch.setBounds(108, 93, 152, 31);
		contentPane.add(fetch);
		
		JButton update = new JButton("UPDATE PRODUCT");
		update.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				UpdateProduct update = new UpdateProduct();
				update.setVisible(true);
				dispose();
			}
		});
		update.setBackground(new Color(153, 102, 102));
		update.setBounds(108, 142, 152, 31);
		contentPane.add(update);
		
		JButton delete = new JButton("DELETE PRODUCT");
		delete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DeleteProduct delete = new DeleteProduct();
				delete.setVisible(true);
				dispose();
			}
		});
		delete.setBackground(new Color(153, 102, 102));
		delete.setBounds(108, 193, 152, 31);
		contentPane.add(delete);
		
		JButton back = new JButton("back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Login login = new Login();
				login.setVisible(true);
				dispose();
				
			}
		});
		back.setBackground(new Color(153, 102, 102));
		back.setBounds(318, 218, 75, 21);
		contentPane.add(back);

	}

}
