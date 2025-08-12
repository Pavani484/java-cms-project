import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.imageio.ImageIO;

public class lab extends JFrame implements ActionListener
	 {
	GridBagConstraints   gc;
     JMenuBar mb;
     JMenu lm;
    JButton  b,b1,b2;
	JPanel p,bl;
   	

    public lab() {
      
    	mb=new JMenuBar();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       // setLocationRelativeTo(null);

       
         p = new JPanel(new GridBagLayout());
         gc = new GridBagConstraints();
        try{
	 Image img = ImageIO.read(new File("C:\\Users\\PAVANI\\Documents\\lab1.jpg"));
	ImageIcon icon = new ImageIcon(img.getScaledInstance(1520,1084, Image.SCALE_SMOOTH));
        JLabel background = new JLabel(icon);
	setContentPane(background);
        
	 setExtendedState(JFrame.MAXIMIZED_BOTH);  // Full screen
          setUndecorated(true);  
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}catch(Exception e){}
	lm=new JMenu("Lab Management System");
	lm.setForeground(Color.MAGENTA);
	lm.setFont(new Font("comic sans ms",Font.PLAIN,24));
	mb=new JMenuBar();
 	mb.add(Box.createHorizontalGlue()); 
 	mb.add(lm);
	 mb.add(Box.createHorizontalGlue()); 
	 setJMenuBar(mb);
         
        setLayout(new BorderLayout());
        bl = new JPanel();
        bl.setLayout(new GridLayout(1, 4, 10, 10));
        bl.setOpaque(false);         
        
        b= new JButton("Computer lab");
	b1=new JButton("Electronics lab");	
	b2=new JButton("Close");

        b1.addActionListener(this);
       b2.addActionListener(this);
       	b.addActionListener(this);
   	

	b1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 	b2.setFont(new Font("comic sans ms",Font.PLAIN,18));
	
	b.setFont(new Font("comic sans ms",Font.PLAIN,18));
	
 	bl.add(b);
        bl.add(b1);
        bl.add(b2);
        

       

         add(bl, BorderLayout.NORTH);

        setVisible(true);
    }

      public static void main(String[] args)
	 {
     	new lab();
         }
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b)
	{
		new clab();		
	}
		if(e.getSource()==b1)
	{
		 new elab();
	}
		if(e.getSource()==b2)
	{
		dispose();
	}

	}
}
