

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

public class Winner extends JFrame implements ActionListener {
	JLabel root;
	JTextArea textArea;
	JButton menu, prev,reveal;
	Winner(){
		getContentPane().setBackground(new Color(255, 255, 255));
		setVisible(true);
		setBounds(550,0,600,850);
		
		textArea = new JTextArea();
		textArea.setFont(new Font("Monospaced", Font.PLAIN, 18));
		textArea.setBackground(new Color(195, 237, 213));
		getContentPane().setLayout(null);
		
		JScrollPane scrollBar = new JScrollPane(textArea);
		scrollBar.setBounds(79, 380, 430, 200);
		getContentPane().add(scrollBar);
		
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/winner.gif")).getImage().getScaledInstance(180, 180, Image.SCALE_DEFAULT)));
		lblNewLabel.setBounds(181, 94, 212, 162);
		getContentPane().add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(184, 221, 219));
		panel.setBounds(148, 302, 284, 48);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Elected Candidate");
		lblNewLabel_1.setBounds(46, 0, 252, 42);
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
		
		reveal = new JButton("");
		reveal.setBackground(new Color(255, 255, 255));
		reveal.setBounds(217, 617, 151, 68);
		reveal.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/gift.gif")).getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT)));
		getContentPane().add(reveal);
		
		JLabel lblNewLabel_2 = new JLabel("Reveal");
		lblNewLabel_2.setFont(new Font("MesloLGS NF", Font.BOLD, 17));
		lblNewLabel_2.setBounds(265, 697, 82, 31);
		getContentPane().add(lblNewLabel_2);
		reveal.addActionListener(this);
		reveal.setBorderPainted(false);
	}
	
	public static void main (String[] args) {
			new Winner();
	}
	
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == menu) {
			setVisible(false);
			new OnlineVotingSystem();
		}
		
		if(e.getSource() == prev) {
			setVisible(false);
			new OnlineVotingSystem();
		}
		
		if(e.getSource() == reveal) {
			try {
				Candidate winner =  MaxHeap.getMax();
			textArea.append("  " +winner.name + " - " + winner.campaignSymbol + " - " + winner.votes+"\n");
			}
			catch (Exception ae) {
				JOptionPane.showMessageDialog(null, "Do a election first!!");
				setVisible(false);
				new OnlineVotingSystem();
			}
			
		}
		
	}
}

