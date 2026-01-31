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

public class DeleteProduct extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					DeleteProduct frame = new DeleteProduct();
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
	public DeleteProduct() {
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
		
		JLabel lblNewLabel = new JLabel("DELETE PRODUCT");
		lblNewLabel.setBounds(160, 0, 137, 18);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Enter Product ID :");
		lblNewLabel_1.setBounds(26, 77, 111, 20);
		contentPane.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setBackground(new Color(0, 255, 255));
		textField.setBounds(168, 78, 96, 18);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton delete = new JButton("DELETE");
		delete.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 try {
			            int productId = Integer.parseInt(textField.getText());
			            
			         // 2. Open Hibernate session
			            SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Product.class).addAnnotatedClass(ProductImage.class).buildSessionFactory();    
			            Session session = factory.openSession();
			            Transaction transaction = session.beginTransaction();

			            // 3. Fetch the product
			            Product product = session.get(Product.class, productId);

			            if (product != null) {
			                // 4. Delete product (images will delete if CascadeType.ALL is set)
			                session.remove(product); // OR session.delete(product);
			                transaction.commit();
			                JOptionPane.showMessageDialog(null, "Product deleted successfully!");
			            } else {
			                JOptionPane.showMessageDialog(null, "Product not found!");
			                transaction.rollback();
			            }

			            // 5. Close session & factory
			            session.close();
			            factory.close();


			        } catch (Exception ex) {
			            ex.printStackTrace();
			        }
			}
		});
		delete.setBackground(new Color(0, 255, 255));
		delete.setBounds(114, 124, 68, 20);
		contentPane.add(delete);
		
		JButton back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ProductDashboard prod = new ProductDashboard();
				prod.setVisible(true);
				dispose();
			}
		});
		back.setBackground(Color.CYAN);
		back.setBounds(239, 124, 68, 20);
		contentPane.add(back);

	}

}
