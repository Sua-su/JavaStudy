package test32;

import java.awt.Color;

import javax.swing.*;

public class ExFrame03 extends JFrame{
	
	ExFrame03(){
		
		setTitle("sec window program");
		setSize(400,200);
		setVisible(true);
		
		JPanel panel = new JPanel();
		panel.setBackground(Color.blue);
		
		JButton button = new JButton("run");
		JButton button2 = new JButton("exit");
		
	    ImageIcon imageIcon = new ImageIcon("img Path");
	    JLabel label = new JLabel(imageIcon);
	    panel.add(label);
		
		panel.add(button);
		panel.add(button2);
		
		add(panel);
	}

	
	public static void main(String[] args) {
		new ExFrame03();
		
	}

}
