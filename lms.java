import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.ImageIO;
public class lms extends JFrame implements ActionListener
{
	GridBagConstraints   gc;
     JMenuBar mb;
     JMenu lm;
    JButton ad,b1,b2,b3,b4,b5;
     public lms()
  {
	
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
     	getContentPane().setBackground(Color.PINK);
 	setSize(d.width,d.height);
	setUndecorated(true);
	mb=new JMenuBar();
	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
	try{
	 Image img = ImageIO.read(new File("C:\\Users\\PAVANI\\Documents\\lm1.jpg"));
	ImageIcon icon = new ImageIcon(img.getScaledInstance(1520,1084, Image.SCALE_SMOOTH));
        JLabel background = new JLabel(icon);
	setContentPane(background);
        
	 setExtendedState(JFrame.MAXIMIZED_BOTH);  // Full screen
          setUndecorated(true);  
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}catch(Exception e){}
	ad=new JButton("admin");
	b1=new JButton("New Student");
	b2=new JButton("New Book");
	b3=new JButton("Issue Book");
	b4=new JButton("Return Book");
	b5=new JButton(" Logout");
	lm=new JMenu("Library Management System");
	lm.setForeground(Color.MAGENTA);
	lm.setFont(new Font("comic sans ms",Font.PLAIN,24));
	mb=new JMenuBar();
 	mb.add(Box.createHorizontalGlue()); 
 	mb.add(lm);
	 mb.add(Box.createHorizontalGlue()); 
	 setJMenuBar(mb);
	addC(ad, 1,1,1,1);
	addC(b1,2,1,1,1);
	addC(b2,2,2,1,1);
	addC(b3,2,3,1,1);
	addC(b4,2,4,1,1);
	addC(b5,2,5,1,1);
	
	ad.addActionListener(this);	
	setVisible(true);

  }

  public static void main(String a[])
  {
 	new lms();
  }
public void addC(Component cc,int r,int c,int w,int h)
{
 gc.gridx=c;
 gc.gridy=r;
 gc.gridwidth=w;
 gc.gridheight=h;
 gc.fill=gc.BOTH;
 add(cc,gc);
}

  public void actionPerformed(ActionEvent e)
  {
	if(e.getSource()==ad)
	{
		remove(ad);
		new ADMIN();	  
	}
     }		
}