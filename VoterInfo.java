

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
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.JScrollBar;
import javax.swing.JScrollPane;

public class VoterInfo extends JFrame implements ActionListener {
	JLabel root;
	JTextArea textArea;
	JButton menu, prev, btn;
	VoterInfo(){
		getContentPane().setBackground(new Color(255, 255, 255));
		setVisible(true);
		setBounds(550,0,600,850);
		
		textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 15));
		textArea.setBackground(new Color(195, 237, 213));
		getContentPane().setLayout(null);
		
		JScrollPane scrollBar = new JScrollPane(textArea);
		scrollBar.setBounds(79, 380, 430, 300);
		getContentPane().add(scrollBar);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/info.gif")).getImage().getScaledInstance(180, 180, Image.SCALE_DEFAULT)));
		lblNewLabel.setBounds(196, 123, 172, 127);
		getContentPane().add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(184, 221, 219));
		panel.setBounds(151, 289, 269, 48);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Voters Information");
		lblNewLabel_1.setBounds(29, 0, 210, 42);
		panel.add(lblNewLabel_1);
		lblNewLabel_1.setFont(new Font("MesloLGS NF", Font.BOLD, 18));
		
		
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
		
		btn = new JButton("");
		btn.setBackground(new Color(255, 255, 255));
		btn.setBounds(207, 716, 144, 61);
		getContentPane().add(btn);
		btn.setBorderPainted(false);
		btn.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/sticky-note.png")).getImage().getScaledInstance(50, 50, Image.SCALE_DEFAULT)));
		btn.addActionListener(this);
	}
	
	public static void main (String[] args) {
			new VoterInfo();
	}
	
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		
		if(e.getSource() == btn) {
			  
			       
			        Voter current = VoterLinkedList.head;
			        while (current != null) {
			        	textArea.append("NID Number: " + current.nidNumber+ "\n");
			        	textArea.append("Name: " + current.name+ "\n");
			        	textArea.append("Date of Birth: " + current.dateOfBirth+ "\n");
			        	textArea.append("Gender: " + current.gender+ "\n");
			        	textArea.append("Address: " + current.address+ "\n");
			        	textArea.append("Phone Number: " + current.phoneNumber+ "\n\n\n");
			          
			            current = current.next;
			        }
			    }
		if(e.getSource() == menu) {
			setVisible(false);
			new OnlineVotingSystem();
		}
		
		if(e.getSource() == prev) {
			setVisible(false);
			new AdminPanel();
		}
		
	}
}

