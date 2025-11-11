package NewP251111;

import javax.swing.JFrame;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JPanel;

// 이벤트 리스너 객체를 생성하기 위한 
// 이벤트 객체에 연관되는 이벤트 리스너 인터페이스를 상속받아 이벤트 리스너 클래스 정의
class MyListener implements ActionListener{

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		System.out.println("Clicked Button!!");
		
	}
	
}

	public class MyFrame extends JFrame {

    // 생성자
    MyFrame() {
        // 프레임 타이틀 설정
        this.setTitle("Su");
        // 프레임 크기 설정
        this.setSize(400, 200);
        // 패널 객체 생성
        JPanel panel = new JPanel();
        // 버튼 생성
        JButton button = new JButton("Click Me");
        // 패널을 프레임에 추가
        this.add(panel);
        // 버튼을 패널에 추가
        panel.add(button);
        
        
        //버튼에 이벤트 등록
        //
        MyListener myListener = new MyListener();
        //무명 클래스 이벤트 처리.
        button.addActionListener(
        		new ActionListener() {
					int count = 0;
					@Override
					public void actionPerformed(ActionEvent e) {
						// TODO Auto-generated method stub
						System.out.println("Click"+count++);
					}
				}
        		);
        	

        this.setVisible(true);
    }
   }









