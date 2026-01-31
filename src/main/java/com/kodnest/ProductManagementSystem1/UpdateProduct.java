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

public class UpdateProduct extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField id;
	private JTextField name;
	private JTextField price;
	private JTextField category;
	private JTextField description;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					UpdateProduct frame = new UpdateProduct();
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
	public UpdateProduct() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBounds(0, 0, 436, 20);
		panel.setBackground(new Color(0, 255, 255));
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("UPDATE PRODUCT");
		lblNewLabel.setBounds(169, 5, 119, 13);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Product ID :");
		lblNewLabel_1.setBounds(20, 40, 102, 20);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel(" Product Name :");
		lblNewLabel_1_1.setBounds(20, 81, 102, 20);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Price :");
		lblNewLabel_1_2.setBounds(20, 121, 102, 20);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Category :");
		lblNewLabel_1_3.setBounds(20, 162, 102, 20);
		contentPane.add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("Description : ");
		lblNewLabel_1_4.setBounds(20, 200, 102, 20);
		contentPane.add(lblNewLabel_1_4);
		
		id = new JTextField();
		id.setBackground(new Color(0, 255, 255));
		id.setBounds(120, 41, 96, 18);
		contentPane.add(id);
		id.setColumns(10);
		
		name = new JTextField();
		name.setColumns(10);
		name.setBackground(Color.CYAN);
		name.setBounds(120, 82, 96, 18);
		contentPane.add(name);
		
		price = new JTextField();
		price.setColumns(10);
		price.setBackground(Color.CYAN);
		price.setBounds(120, 122, 96, 18);
		contentPane.add(price);
		
		category = new JTextField();
		category.setColumns(10);
		category.setBackground(Color.CYAN);
		category.setBounds(120, 163, 96, 18);
		contentPane.add(category);
		
		description = new JTextField();
		description.setColumns(10);
		description.setBackground(Color.CYAN);
		description.setBounds(120, 201, 96, 18);
		contentPane.add(description);
		
		JButton update = new JButton("UPDATE");
		update.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
                    int productId = Integer.parseInt(id.getText());
                    String pname = name.getText();
                    int pprice = Integer.parseInt(price.getText());
                    String pcategory = category.getText();
                    String pdescription = description.getText();

                    SessionFactory factory = new Configuration()
                            .configure("hibernate.cfg.xml")
                            .addAnnotatedClass(Product.class)
                            .buildSessionFactory();
                    Session session = factory.openSession();
                    Transaction tx = session.beginTransaction();

                    Product product = session.get(Product.class, productId);
                    if (product != null) {
                        product.setPname(pname);
                        product.setPrice(pprice);
                        product.setCategory(pcategory);
                        product.setDes(pdescription);

                        session.persist(product);
                        tx.commit();
                        JOptionPane.showMessageDialog(null, "Product updated successfully!");
                    } else {
                        JOptionPane.showMessageDialog(null, "Product not found!");
                    }

                    session.close();
                    factory.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
			}
		});
		update.setBackground(new Color(0, 255, 255));
		update.setBounds(97, 233, 84, 20);
		contentPane.add(update);
		
		JButton back = new JButton("BACK");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ProductDashboard prod = new ProductDashboard();
				prod.setVisible(true);
				dispose();
			}
		});
		back.setBackground(Color.CYAN);
		back.setBounds(228, 233, 84, 20);
		contentPane.add(back);
		
		JButton fetch = new JButton("FETCH");
		fetch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 try {
			            int productId = Integer.parseInt(id.getText()); // get ID from text field
			            
			            // Create Hibernate session
			            SessionFactory factory = new Configuration()
			                    .configure("hibernate.cfg.xml")
			                    .addAnnotatedClass(Product.class)
			                    .buildSessionFactory();
			            Session session = factory.openSession();

			            // Fetch product by ID
			            Product product = session.get(Product.class, productId);

			            if (product != null) {
			                // Populate text fields
			                name.setText(product.getPname());
			                price.setText(String.valueOf(product.getPrice()));
			                category.setText(product.getCategory());
			                description.setText(product.getDes());
			            } else {
			                JOptionPane.showMessageDialog(null, "Product not found!");
			            }

			            // Close session and factory
			            session.close();
			            factory.close();
				 } catch(Exception e1) {
					 e1.printStackTrace();
				 }
				
			}
		});
		fetch.setBackground(Color.CYAN);
		fetch.setBounds(262, 40, 84, 20);
		contentPane.add(fetch);

	}

}
