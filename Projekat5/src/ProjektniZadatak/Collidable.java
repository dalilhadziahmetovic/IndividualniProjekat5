package ProjektniZadatak;
import javax.swing.JFrame;
import javax.swing.JTextField;
public class Collidable {
	

	 
	public static void main(String[] args) {
		JFrame f = new JFrame("Konverter");
		f.setSize(250,150);
		f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		f.setLayout(null);

		JTextField t = new JTextField();
		t.setBounds(20,20,100,20);
		f.add(t);
	}
	}

