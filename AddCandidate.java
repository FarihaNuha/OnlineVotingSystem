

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
import javax.swing.JRadioButton;

public class AddCandidate extends JFrame implements ActionListener {
	JButton submit, menu, prev; 
	
	private JTextField textField;
	private JTextField tfname;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField tfsymbol;
	AddCandidate(){
		getContentPane().setBackground(new Color(255, 255, 255));
		setVisible(true);
		setBounds(550,0,600,850);
		getContentPane().setLayout(null);
		
		JLabel vl = new JLabel("");
		vl.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/speech.gif")).getImage().getScaledInstance(180, 180, Image.SCALE_DEFAULT)));
		vl.setBackground(new Color(255, 255, 255));
		vl.setBounds(217, 47, 172, 136);
		getContentPane().add(vl);
		
		JLabel title = new JLabel("Candidate Panel");
		title.setFont(new Font("Monospaced", Font.BOLD, 20));
		title.setBounds(193, 180, 196, 44);
		getContentPane().add(title);
		
		JLabel lblNewLabel = new JLabel("Candidate NID No:");
		lblNewLabel.setFont(new Font("DialogInput", Font.BOLD, 16));
		lblNewLabel.setBounds(61, 254, 179, 44);
		getContentPane().add(lblNewLabel);
		
		JLabel lblVoterName = new JLabel("Candidate Name:");
		lblVoterName.setFont(new Font("DialogInput", Font.BOLD, 16));
		lblVoterName.setBounds(61, 317, 179, 44);
		getContentPane().add(lblVoterName);
		
		JLabel lblNewLabel_1_1 = new JLabel("Date of Birth:");
		lblNewLabel_1_1.setFont(new Font("DialogInput", Font.BOLD, 16));
		lblNewLabel_1_1.setBounds(61, 454, 179, 44);
		getContentPane().add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Gender:");
		lblNewLabel_1_2.setFont(new Font("DialogInput", Font.BOLD, 16));
		lblNewLabel_1_2.setBounds(61, 516, 179, 44);
		getContentPane().add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Address:");
		lblNewLabel_1_3.setFont(new Font("DialogInput", Font.BOLD, 16));
		lblNewLabel_1_3.setBounds(61, 588, 179, 44);
		getContentPane().add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("Phone no:");
		lblNewLabel_1_4.setFont(new Font("DialogInput", Font.BOLD, 16));
		lblNewLabel_1_4.setBounds(61, 660, 179, 44);
		getContentPane().add(lblNewLabel_1_4);
		
		textField = new JTextField();
		textField.setBounds(251, 258, 248, 41);
		getContentPane().add(textField);
		textField.setColumns(10);
		
		tfname = new JTextField();
		tfname.setColumns(10);
		tfname.setBounds(251, 321, 248, 41);
		getContentPane().add(tfname);
		
		textField_2 = new JTextField();
		textField_2.setColumns(10);
		textField_2.setBounds(251, 457, 248, 41);
		getContentPane().add(textField_2);
		
		textField_3 = new JTextField();
		textField_3.setColumns(10);
		textField_3.setBounds(251, 591, 248, 41);
		getContentPane().add(textField_3);
		
		textField_4 = new JTextField();
		textField_4.setColumns(10);
		textField_4.setBounds(251, 663, 248, 41);
		getContentPane().add(textField_4);
		
		JRadioButton rdbtnNewRadioButton = new JRadioButton("Male");
		rdbtnNewRadioButton.setBackground(new Color(255, 255, 255));
		rdbtnNewRadioButton.setBounds(251, 528, 114, 25);
		getContentPane().add(rdbtnNewRadioButton);
		
		JRadioButton rdbtnNewRadioButton_1 = new JRadioButton("Female");
		rdbtnNewRadioButton_1.setBackground(new Color(255, 255, 255));
		rdbtnNewRadioButton_1.setBounds(385, 528, 114, 25);
		getContentPane().add(rdbtnNewRadioButton_1);
		
		submit = new JButton("");
		submit.setBackground(new Color(255, 255, 255));
		submit.setIcon(new ImageIcon(new ImageIcon(ClassLoader.getSystemResource("icons/submit.png")).getImage().getScaledInstance(80, 80, Image.SCALE_DEFAULT)));
		submit.setBounds(193, 771, 163, 50);
		submit.addActionListener(this);
		submit.setBorderPainted(false);
		getContentPane().add(submit);
		
	
		JLabel lblVoterName_1 = new JLabel("Campaign Symbol");
		lblVoterName_1.setFont(new Font("DialogInput", Font.BOLD, 16));
		lblVoterName_1.setBounds(61, 390, 179, 44);
		getContentPane().add(lblVoterName_1);
		
		tfsymbol = new JTextField();
		tfsymbol.setColumns(10);
		tfsymbol.setBounds(251, 393, 248, 41);
		getContentPane().add(tfsymbol);
		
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
			new AddCandidate();
	}
	
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		
		
		if(e.getSource() == menu) {
			setVisible(false);
			new OnlineVotingSystem();
		}
		
		if(e.getSource() == prev) {
			setVisible(false);
			new AdminPanel();
		}
		
		if (e.getSource()==submit) {
			MaxHeap.insert(new Candidate(tfname.getText(), tfsymbol.getText()));
			JOptionPane.showMessageDialog(null, "Candidate added successfully!");
			setVisible(false);
			new AdminPanel();
		}
	}
}
