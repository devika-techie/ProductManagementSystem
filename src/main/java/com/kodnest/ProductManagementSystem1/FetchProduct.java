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

public class FetchProduct extends JFrame {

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
					FetchProduct frame = new FetchProduct();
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
	public FetchProduct() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(0, 255, 255));
		panel.setBounds(10, 0, 436, 17);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("VIEW PRODUCT");
		lblNewLabel.setBounds(155, 0, 96, 17);
		panel.add(lblNewLabel);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(21, 41, 389, 165);
		contentPane.add(scrollPane);
		
		table = new JTable();
		table.setBackground(new Color(0, 255, 255));
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				"pid", "pname", "price", "des", "category"
			}
		));
		scrollPane.setColumnHeaderView(table);
		
		JButton back = new JButton("Back");
		back.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ProductDashboard prod = new ProductDashboard();
				prod.setVisible(true);
				dispose();
			}
		});
		back.setBackground(new Color(0, 255, 255));
		back.setBounds(313, 233, 84, 20);
		contentPane.add(back);
		
		  fetchProducts();

	}
	  private void fetchProducts() {
	        try {
	            // Hibernate session
	        	 SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Product.class).addAnnotatedClass(ProductImage.class).buildSessionFactory();    
	            Session session = factory.openSession();
	            

	            List<Product> products = session.createQuery("from Product", Product.class).list();
	            DefaultTableModel model = (DefaultTableModel) table.getModel();
	            model.setRowCount(0); // Clear table first

	            for (Product p : products) {
	                // Get first image URL if exists
	                String imageUrl = "";
	                if (p.getImage() != null && !p.getImage().isEmpty()) {
	                    imageUrl = p.getImage().get(0).getImageurl();
	                }

	                model.addRow(new Object[] {
	                        p.getPid(),
	                        p.getPname(),
	                        p.getPrice(),
	                        p.getDes(),
	                        p.getCategory(),
	                        imageUrl
	                });
	            }

	            session.close();
	            factory.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }	         

}
