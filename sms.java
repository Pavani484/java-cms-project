import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.ImageIO;


public class sms extends JFrame implements ActionListener
{
   	
     JMenuBar mb,mb1;
     JMenu adm,dat;
	JMenu sm;
     JMenuItem stu,pd,bac,lin,lot,xit,ad;
     public sms()
  {
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
	getContentPane().setBackground(Color.PINK);
 	setSize(d.width,d.height);
	//setUndecorated(true);
	mb1=new JMenuBar();
	mb=new JMenuBar();
	
	try{
	 Image img = ImageIO.read(new File("C:\\Users\\PAVANI\\Documents\\stu1.png"));
	ImageIcon icon = new ImageIcon(img.getScaledInstance(1520,1084, Image.SCALE_SMOOTH));
                JLabel background = new JLabel(icon);
	setContentPane(background);
                setLayout(new BorderLayout());

	 setExtendedState(JFrame.MAXIMIZED_BOTH);  // Full screen
             //   setUndecorated(true);  
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}catch(Exception e){}


	adm=new JMenu("ADMINISTRATION");
	dat=new JMenu("DATA MANAGEMENT");
	sm=new JMenu("Student Management System");
	lin=new JMenuItem("LOGIN");
	lot=new JMenuItem("LOGOUT");
	xit=new JMenuItem("EXIT");
	bac=new JMenuItem("BACK");
	stu=new JMenu("STUDENT");
	pd=new JMenuItem("Student Registered form");
	ad=new JMenuItem("Student Registration form");
	

	
	
	adm.setFont(new Font("comic sans ms",Font.PLAIN,24));
	dat.setFont(new Font("comic sans ms",Font.PLAIN,24));	
   	lin.setFont(new Font("comic sans ms",Font.PLAIN,24));
	 sm.setFont(new Font("comic sans ms",Font.PLAIN,24));
	lot.setFont(new Font("comic sans ms",Font.PLAIN,24));
	xit.setFont(new Font("comic sans ms",Font.PLAIN,24));
	

	bac.setFont(new Font("comic sans ms",Font.PLAIN,24));
	stu.setFont(new Font("comic sans ms",Font.PLAIN,24));
	pd.setFont(new Font("comic sans ms",Font.PLAIN,24));
	ad.setFont(new Font("comic sans ms",Font.PLAIN,24));
	

	setJMenuBar(mb);
	mb1.add(sm);
	mb.add(adm);
	mb.add(dat);

	adm.add(lin);
	adm.add(lot);
	adm.add(xit);
	adm.add(bac);
	
	dat.add(stu);
	stu.add(pd);
	stu.add(ad);	
	adm.setMnemonic(KeyEvent.VK_A);
	dat.setMnemonic(KeyEvent.VK_D);
	lin.setMnemonic(KeyEvent.VK_L);
	lot.setMnemonic(KeyEvent.VK_O);	
	xit.setMnemonic(KeyEvent.VK_X);
	bac.setMnemonic(KeyEvent.VK_B);
	
	stu.setMnemonic(KeyEvent.VK_S);
	pd.setMnemonic(KeyEvent.VK_D);
	ad.setMnemonic(KeyEvent.VK_N);
	
	



	lin.addActionListener(this);
	lot.addActionListener(this);
	xit.addActionListener(this);
	bac.addActionListener(this);
	stu.addActionListener(this);
	pd.addActionListener(this);
	ad.addActionListener(this);

	
	dat.setEnabled(false);
	lot.setEnabled(false);

	setVisible(true);

  }
  public static void main(String a[])
  {
 	new sms();
  }
  public void actionPerformed(ActionEvent e)
  {
	if(e.getSource()==lin)
	{
		new Student(this);
	  
	}
	if(e.getSource()==lot)
	{
	 	lin.setEnabled(true);
	   	xit.setEnabled(true);
		lot.setEnabled(false);
		dat.setEnabled(false);
	}
	if(e.getSource()==xit)
	{
	 if(JOptionPane.showConfirmDialog(null,"ARE YOU SURE TO EXIT","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)
	
 	System.exit(0);
	
	}
	if(e.getSource()==bac)
	{
		dispose();
	}
		

	if(e.getSource()==pd)
	{
		new stu();
	}
	if(e.getSource()==ad)
	{
		new newstu();
	}

     }		
}