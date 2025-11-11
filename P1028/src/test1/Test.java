package test1;

import java.awt.Color;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

class MyFrame extends JFrame {
	public MyFrame() {
		setTitle("프레임 만들기 ");
		setSize(400, 200);
		setVisible(true);
		
		
		//	보조프레임 패널을 프레임에 추가
		JPanel panel = new JPanel();
		// 패널의 색상을 설정한다
		panel.setBackground(Color.red);
		//만들어진 패널을 프레임에 추가
		this.add(panel);
		
		
		// 프레임에 아이콘 이미지를 생성한다
		ImageIcon icon = new ImageIcon("\\Users\\su\\Documents\\document\\404.jpeg");
		this.setIconImage(icon.getImage());
		setVisible(true);
		
		
		
		
	}
}




public class Test {

	public static void main(String[] args) {
		
		MyFrame obj = new MyFrame();

	}

}
