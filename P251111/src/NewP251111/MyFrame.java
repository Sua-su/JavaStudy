package NewP251111;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.AbstractButton;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;


class MyListener implements ActionListener{
int count = 0;

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		System.out.println("Click" + count++);
		
	}
	
}

public class MyFrame extends JFrame {	
	
	MyFrame() {
		
        JPanel panel = new JPanel();
        JButton button = new JButton("Click Me Count");
        this.add(panel);
        panel.add(button);
        this.setSize(400, 200);
        this.setTitle("Su");

        MyListener myListener = new MyListener();
        button.addActionListener(myListener);

        this.setVisible(true);
        
	}
}
