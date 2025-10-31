

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.BorderLayout;
import javax.swing.SwingConstants;
import java.awt.Font;
import java.awt.Image;

import javax.swing.JPanel;
import java.awt.Color;

import javax.swing.ComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;

public class GiveVote extends JFrame implements ActionListener {
	JButton submit, back, menu, prev; 
	JLabel root;
	JComboBox comboBox;
	GiveVote(){
		getContentPane().setBackground(new Color(255, 255, 255));
		setVisible(true);
		setBounds(550,0,600,850);
		getContentPane().setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("");
		lblNewLabel_1.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/politics.gif")).getImage().getScaledInstance(200, 200, Image.SCALE_DEFAULT)));
		lblNewLabel_1.setBounds(186, 66, 213, 198);
		getContentPane().add(lblNewLabel_1);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 188, 188));
		panel.setBounds(108, 328, 384, 46);
		getContentPane().add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Vote For One Candidate Only*");
		lblNewLabel.setBounds(77, 12, 229, 21);
		panel.add(lblNewLabel);
		lblNewLabel.setFont(new Font("Dialog", Font.BOLD, 15));
		
		Vector<String> campaignSymbols = new Vector<>();
		for (Candidate candidate : MaxHeap.candidates) {
		    campaignSymbols.add(candidate.campaignSymbol);
		}

		
		comboBox = new JComboBox(campaignSymbols);
		comboBox.setBounds(150, 447, 299, 46);
		getContentPane().add(comboBox);
		
		submit = new JButton("");
		submit.setBackground(new Color(255, 255, 255));
		submit.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/submit.png")).getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT)));
		submit.setBounds(216, 623, 163, 50);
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
			new GiveVote();
	}
	
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		
		if(e.getSource() == menu) {
			setVisible(false);
			new OnlineVotingSystem();
		}
		
		if(e.getSource() == prev) {
			setVisible(false);
			new VoterEntry();
		}
		
		if(e.getSource() == submit) {
			String selectedSymbol = (String) comboBox.getSelectedItem();
			MaxHeap.raiseVotes(selectedSymbol);
			JOptionPane.showMessageDialog(null, "Your voting was successful");
			setVisible(false);
			new OnlineVotingSystem();
		}
		
	}
}
