import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTextField;

public class Login extends JFrame implements ActionListener {
	JButton submit, menu, prev; 
	 JTextField tf1;
	 JTextField tf2;
	Login(){
		getContentPane().setBackground(new Color(255, 255, 255));
		setVisible(true);
		setBounds(550,0,600,850);
		getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/login.gif")).getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT)));
		lblNewLabel.setBounds(210, 135, 176, 159);
		getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Username:");
		lblNewLabel_1.setFont(new Font("MesloLGS NF", Font.BOLD, 16));
		lblNewLabel_1.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/username.png")).getImage().getScaledInstance(40, 40, Image.SCALE_DEFAULT)));
		lblNewLabel_1.setBounds(76, 413, 148, 38);
		getContentPane().add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Password:");
		lblNewLabel_1_1.setFont(new Font("MesloLGS NF", Font.BOLD, 16));
		lblNewLabel_1_1.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/password.png")).getImage().getScaledInstance(40, 40, Image.SCALE_DEFAULT)));
		lblNewLabel_1_1.setBounds(76, 548, 148, 38);
		getContentPane().add(lblNewLabel_1_1);
		
		tf1 = new JTextField();
		tf1.setBounds(272, 406, 222, 45);
		getContentPane().add(tf1);
		tf1.setColumns(10);
		
		tf2 = new JTextField();
		tf2.setColumns(10);
		tf2.setBounds(272, 546, 222, 45);
		getContentPane().add(tf2);
		
		submit = new JButton("");
		submit.setBackground(new Color(255, 255, 255));
		submit.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/submit.png")).getImage().getScaledInstance(100, 100, Image.SCALE_DEFAULT)));
		submit.setBounds(200, 660, 155, 52);
		submit.addActionListener(this);
		submit.setBorderPainted(false);
		getContentPane().add(submit);
		
		menu = new JButton("");
		menu.setBackground(new Color(255, 255, 255));
		menu.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/menu.png")).getImage().getScaledInstance(50, 50, Image.SCALE_DEFAULT)));
		menu.setBounds(30, 61, 69, 61);
		menu.setBorderPainted(false);
		menu.addActionListener(this);
		getContentPane().add(menu);
		
		prev = new JButton("");
		prev.setBackground(new Color(255, 255, 255));
		prev.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/left-arrow.png")).getImage().getScaledInstance(50, 50, Image.SCALE_DEFAULT)));
		prev.setBounds(470, 61, 69, 61);
		prev.setBorderPainted(false);
		prev.addActionListener(this);
		getContentPane().add(prev);
		
		
		
	}
	
	public static void main (String[] args) {
			new Login();
	}
	
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if (e.getSource() == submit) {
			setVisible(false);
			new AdminPanel();
		}
	
		if(e.getSource() == menu) {
			setVisible(false);
			new OnlineVotingSystem();
		}
		
		if(e.getSource() == prev) {
			setVisible(false);
			new OnlineVotingSystem();
		}
	
	
	}
}
