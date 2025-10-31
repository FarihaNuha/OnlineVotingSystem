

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

public class AdminPanel extends JFrame implements ActionListener {
	JButton menu, prev, candidate, standing, voters; 
	JLabel root;
	AdminPanel(){
		getContentPane().setBackground(new Color(255, 255, 255));
		setVisible(true);
		setBounds(550,0,600,850);
		getContentPane().setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/interface.gif")).getImage().getScaledInstance(250, 250, Image.SCALE_DEFAULT)));
		lblNewLabel_1.setBounds(167, 33, 261, 220);
		getContentPane().add(lblNewLabel_1);
		
		 candidate = new JButton("Add Candidate");
		candidate.setFont(new Font("Hack", Font.BOLD, 16));
		candidate.setBackground(new Color(255, 255, 255));
		candidate.setBounds(152, 375, 297, 82);
		candidate.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/candidate.gif")).getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT)));
		getContentPane().add(candidate);
		candidate.setBorderPainted(false);
		candidate.addActionListener(this);
		
		 standing = new JButton("Show Standings");
		standing.setFont(new Font("Hack", Font.BOLD, 16));
		standing.setBackground(new Color(255, 255, 255));
		standing.setBounds(152, 486, 297, 82);
		standing.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/standing.gif")).getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT)));
		getContentPane().add(standing);
		standing.setBorderPainted(false);
		standing.addActionListener(this);
		
		 voters = new JButton("Show Voters");
		voters.setFont(new Font("Hack", Font.BOLD, 16));
		voters.setBackground(new Color(255, 255, 255));
		voters.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/voter.gif")).getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT)));
		voters.setBounds(138, 597, 297, 87);
		getContentPane().add(voters);
		voters.setBorderPainted(false);
		voters.addActionListener(this);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(151, 231, 223));
		panel.setBounds(169, 284, 273, 52);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Admin Panel");
		lblNewLabel.setBounds(67, 12, 132, 26);
		panel.add(lblNewLabel);
		lblNewLabel.setFont(new Font("MesloLGS NF", Font.BOLD, 20));
		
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
			new AdminPanel();
	}
	
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		if(e.getSource() == menu) {
			setVisible(false);
			new OnlineVotingSystem();
		}
		
		if(e.getSource() == prev) {
			setVisible(false);
			new Login();
		}
		
		if(e.getSource() == candidate) {
			setVisible(false);
			new AddCandidate();
		}
		if(e.getSource() == standing) {
			setVisible(false);
			new Standing();
		}
		if(e.getSource() == voters) {
			setVisible(false);
			new VoterInfo();
		}
		
		
	}
}
