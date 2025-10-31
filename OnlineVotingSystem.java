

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

public class OnlineVotingSystem extends JFrame implements ActionListener {
	JButton voter, admin, Winner; 
	JLabel root;
	OnlineVotingSystem(){
		getContentPane().setBackground(new Color(255, 255, 255));
		setVisible(true);
		setBounds(550,0,600,850);
		getContentPane().setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Online Voting System");
		lblNewLabel.setFont(new Font("MesloLGS NF", Font.BOLD, 20));
		lblNewLabel.setBounds(183, 280, 261, 52);
		getContentPane().add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/voting.gif")).getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT)));
		lblNewLabel_1.setBounds(167, 33, 261, 220);
		getContentPane().add(lblNewLabel_1);
		
		 voter = new JButton("Voter Panel");
		voter.setFont(new Font("Hack", Font.BOLD, 16));
		voter.setBackground(new Color(255, 255, 255));
		voter.setBounds(183, 375, 245, 82);
		voter.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/family-tree.gif")).getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT)));
		getContentPane().add(voter);
		voter.setBorderPainted(false);
		voter.addActionListener(this);
		
		 admin = new JButton("Admin Panel");
		admin.setFont(new Font("Hack", Font.BOLD, 16));
		admin.setBackground(new Color(255, 255, 255));
		admin.setBounds(183, 506, 241, 82);
		admin.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/adminpanel.gif")).getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT)));
		getContentPane().add(admin);
		admin.setBorderPainted(false);
		admin.addActionListener(this);
		
		 Winner = new JButton("Winner");
		Winner.setFont(new Font("Hack", Font.BOLD, 16));
		Winner.setBackground(new Color(255, 255, 255));
		Winner.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/trophy.gif")).getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT)));
		Winner.setBounds(167, 625, 241, 87);
		getContentPane().add(Winner);
		Winner.setBorderPainted(false);
		Winner.addActionListener(this);
		
		
	}
	
	public static void main (String[] args) {
			new OnlineVotingSystem();
	}
	
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == Winner) {
			setVisible(false);
			new Winner();
		}
		if(e.getSource() == voter) {
			setVisible(false);
			new VoterEntry();
		}
		if(e.getSource() == admin) {
			setVisible(false);
			new Login();
		}
		
	}
}
