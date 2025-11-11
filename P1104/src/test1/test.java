package test1;

import java.awt.Color;
import java.awt.GridLayout;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

class MyNewFrame extends JFrame{
	
	//버튼을 위한 필드를 만든다 
	JButton button1;    //텍스트
	JButton button2;	//아이콘
	JButton button3;	// 텍스트 + 아이콘 
	
	
	
	//생성자를 만든다
	MyNewFrame() {
		// size, title
		this.setTitle("NewTitle");
		this.setSize(600, 500);
		
		
		
		// 패널 객체 생성하여 프레임에 추가
		JPanel panel;
		panel = new JPanel();
		
		
		panel.setLayout(new GridLayout(2,2));
		//패널의 바탕색
		Color color = new Color(255,0,0);
		panel.setBackground(color);
		this.add(panel);
		
		
		// 	버튼 하나를 생성하여 패널에 추가한ㄷ
		button1 = new JButton("NewButton1");
		panel.add(button1);
		
		ImageIcon icon = new ImageIcon("\\Users\\su\\Desktop\\500.png");
		Image image = icon.getImage();
		Image newImage = image.getScaledInstance(25, 25, java.awt.Image.SCALE_SMOOTH);
		button2 = new JButton(icon);
		panel.add(button2);
		
		button3 = new JButton("NewButton", icon);
		panel.add(button3);
		
		
		
		
		// 텍스트 필드 추가
		JTextField text = new JTextField(10);
		panel.add(text);
		
		
		
		
		//체크박스
		
		JCheckBox cb1 = new JCheckBox();
		JCheckBox cb2 = new JCheckBox("CAT");
		JCheckBox cb3 = new JCheckBox("DOG", true);
		panel.add(cb1);
		panel.add(cb2);
		panel.add(cb3);

		
		
		
		//프레임 보이게 한다
		this.setVisible(true);
		
		
		
		
		
		
		
		
	}
	
	
}



public class test {

	
	
	public static void main(String[] args) {
		
		MyNewFrame obj = new MyNewFrame();

		
		
		
	}

}
