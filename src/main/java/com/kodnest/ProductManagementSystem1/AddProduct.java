package com.kodnest.ProductManagementSystem1;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.awt.event.ActionEvent;

public class AddProduct extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField pname;
	private JTextField price;
	private JTextField desc;
	private JTextField cat;
	private JTextField img;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AddProduct frame = new AddProduct();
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
	public AddProduct() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 255, 255));
		panel.setBounds(0, 0, 436, 20);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("ADD PRODUCT");
		lblNewLabel.setBounds(168, 5, 116, 13);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Product Name :");
		lblNewLabel_1.setBounds(29, 43, 113, 20);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Enter Price :");
		lblNewLabel_1_1.setBounds(29, 83, 97, 20);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Enter Description :");
		lblNewLabel_1_2.setBounds(29, 124, 97, 20);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Enter Category :");
		lblNewLabel_1_3.setBounds(29, 165, 97, 20);
		contentPane.add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("Enter ImageUrl :");
		lblNewLabel_1_4.setBounds(29, 205, 97, 20);
		contentPane.add(lblNewLabel_1_4);
		
		pname = new JTextField();
		pname.setBackground(new Color(0, 255, 255));
		pname.setBounds(180, 44, 106, 18);
		contentPane.add(pname);
		pname.setColumns(10);
		
		price = new JTextField();
		price.setColumns(10);
		price.setBackground(Color.CYAN);
		price.setBounds(180, 84, 106, 18);
		contentPane.add(price);
		
		desc = new JTextField();
		desc.setColumns(10);
		desc.setBackground(Color.CYAN);
		desc.setBounds(180, 125, 106, 18);
		contentPane.add(desc);
		
		cat = new JTextField();
		cat.setColumns(10);
		cat.setBackground(Color.CYAN);
		cat.setBounds(180, 166, 106, 18);
		contentPane.add(cat);
		
		img = new JTextField();
		img.setColumns(10);
		img.setBackground(Color.CYAN);
		img.setBounds(180, 206, 106, 18);
		contentPane.add(img);
		
		JButton add = new JButton("ADD");
		add.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String productName = pname.getText();
				int prices = Integer.parseInt(price.getText()); 
				String description = desc.getText();
				String category = cat.getText();
				String imageurl = img.getText();
				Product product = new Product(productName, prices, description, category);
				ProductImage pimg = new ProductImage(imageurl);
				pimg.setProduct(product);
				List<ProductImage> images = new ArrayList<>();
				images.add(pimg);
				product.setImage(images);
				Session session = HibernateUtil.getSession();
			    Transaction tx = session.beginTransaction();

			    session.persist(product); 

			    tx.commit();
			    session.close();

			    JOptionPane.showMessageDialog(null, "Product & Image Added Successfully");
							
							
							
							
			}
		});
		add.setBackground(new Color(0, 255, 255));
		add.setBounds(146, 234, 75, 20);
		contentPane.add(add);
		
		JButton back = new JButton("BACK");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ProductDashboard prod = new ProductDashboard();
				prod.setVisible(true);
				dispose();
			}
		});
		back.setBackground(Color.CYAN);
		back.setBounds(286, 234, 75, 20);
		contentPane.add(back);

	}

}
