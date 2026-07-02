import javax.swing.*;
import java.awt.*;


public class exercise2 {
	
	public static void main (String[] args) {
		JFrame f1 = new JFrame("Exercice2");
		f1.setLocationRelativeTo(null);
		f1.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		
		
		JButton[] btArray = new JButton[5];
		String [] buttonText ={"North","South","Center","East","West"};
		
		for(int i =0; i<5; i++){
				btArray[i] = new JButton(buttonText[i]);
				btArray[i].setFont (new Font("" ,1 ,30 ));
				f1.add(buttonText[i] ,btArray[i]);
			}
			
		f1.pack();
		f1.setVisible(true);
	}
}

