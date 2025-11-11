package p1106;

import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class Calculaotr2 extends JFrame{
	
	//생성자 
	public Calculaotr2(String title1) {
		this.setTitle(title1);
		this.setSize(600, 400);
		
		//setLayout(new FlowLayout());
		
		//3개의 패널을 생성한다. 상, 중, 하
		JPanel topPanel = new JPanel();
		topPanel.setBounds(0, 60, 600, 60);
		topPanel.setBackground(new Color(0,200,0));
		
		JPanel middlePanelOne = new JPanel();
		middlePanelOne.setBounds(150, 120, 300, 120);
		middlePanelOne.setBackground(new Color(70,100,230));

		JPanel middlePanelTwo = new JPanel();
		middlePanelTwo.setBounds(0, 180, 600, 120);
		middlePanelTwo.setBackground(new Color(30,170,0));

		

		
		JPanel bottomPanel = new JPanel();
		bottomPanel.setBounds(0,240,600,140);
		bottomPanel.setBackground(new Color(100,100,255));
		
		//topPanel에 계산기 레이블만 추가한다.
		JLabel title = new JLabel("계산기", JLabel.CENTER);
		//폰트 
		Font font = new Font("명조체", Font.BOLD, 30);
		title.setFont(font);
		
		
		//색상
		//title.setForeground(Color.red);
		Color c =new Color(255, 0, 0);
		title.setForeground(c);
		
		
		topPanel.add(title);
		
		//패널을 프레임에 추가한다.
		this.add(topPanel);
		
		
		//middleOne패널에 숫자를 입력 할 수 있는 텍스트 필드 2개를 추가한다.
		JTextField num1TXField = new JTextField(5);
		JTextField num2TXField = new JTextField(5);
		middlePanelOne.add(num1TXField);
		middlePanelOne.add(num2TXField);
		
		
		
		//middletwo패널에 +, - 버튼 두개를 추가한다 ,
		
		middlePanelTwo.setLayout(new GridLayout(2,2));
		JButton plusButton = new JButton("+");
		JButton minusButton = new JButton("-");
		JButton mutiButton = new JButton("*");
		JButton divButton = new JButton("/");
		middlePanelTwo.add(mutiButton);
		middlePanelTwo.add(divButton);		
		middlePanelTwo.add(plusButton);
		middlePanelTwo.add(minusButton);
		
		
		
		//bottomPanel에 계산결과 레이블과 결과 숫자가 들어갈 빈 레이블을 추가한다.
		JLabel label01 = new JLabel("계산결과 : ");
		JLabel resultLabel = new JLabel("");
		bottomPanel.add(label01);
		bottomPanel.add(resultLabel);
		
		
		//panel을 프레임에 추가한다
		this.add(topPanel);
		this.add(middlePanelOne);
		this.add(middlePanelTwo);
		this.add(bottomPanel);
		
		
		
		this.setVisible(true);
		
		
		
		
		
		
	}

}














