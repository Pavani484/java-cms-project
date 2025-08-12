import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.imageio.ImageIO;

public class ins extends JFrame 
	 {
	     JMenuBar mb;
     JMenu lm;
   	

    public ins() {
      
    	mb=new JMenuBar();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       // setLocationRelativeTo(null);
	
       
               try{
	 Image img = ImageIO.read(new File("C:\\Users\\PAVANI\\Documents\\elab1.png"));
	ImageIcon icon = new ImageIcon(img.getScaledInstance(1520,1084, Image.SCALE_SMOOTH));
        JLabel background = new JLabel(icon);
	setContentPane(background);
        
	 setExtendedState(JFrame.MAXIMIZED_BOTH);  // Full screen
          setUndecorated(true);  
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}catch(Exception e){}
	lm=new JMenu("Instruments");
	lm.setForeground(Color.MAGENTA);
	lm.setFont(new Font("comic sans ms",Font.PLAIN,24));
	mb=new JMenuBar();
 	mb.add(Box.createHorizontalGlue()); 
 	mb.add(lm);
	 mb.add(Box.createHorizontalGlue()); 
	 setJMenuBar(mb);
         
               setVisible(true);
    }

       public static void main(String[] args)
	 {
     	new ins();
         }
}