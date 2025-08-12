import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.io.*;
import javax.imageio.ImageIO;


public class cms extends JFrame implements ActionListener
{
   	
     JMenuBar mb;
     JMenu adm,dat;
     JMenuItem lin,lot,xit,emp,epd,ead,bac;
     public cms()
  {
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
	getContentPane().setBackground(Color.PINK);
 	setSize(d.width,d.height);
	setUndecorated(true);
	mb=new JMenuBar();
	try{
	 Image img = ImageIO.read(new File("C:\\Users\\PAVANI\\Documents\\mmm1.jpg"));
	ImageIcon icon = new ImageIcon(img.getScaledInstance(1520,1084, Image.SCALE_SMOOTH));
                JLabel background = new JLabel(icon);
	setContentPane(background);
                setLayout(new BorderLayout());

	 setExtendedState(JFrame.MAXIMIZED_BOTH);  // Full screen
                setUndecorated(true);  
                setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}catch(Exception e){}


	adm=new JMenu("ADMINISTRATION");
	dat=new JMenu("DATA MANAGEMENT");
	lin=new JMenuItem("LOGIN");
	lot=new JMenuItem("LOGOUT");
	xit=new JMenuItem("EXIT");
	bac=new JMenuItem("BACK");
	emp=new JMenu("EMPLOYEE");
	epd=new JMenuItem("Personal Details");
	ead=new JMenuItem("Academic Details");
	
	

	
	adm.setFont(new Font("comic sans ms",Font.PLAIN,24));
	dat.setFont(new Font("comic sans ms",Font.PLAIN,24));	
   	lin.setFont(new Font("comic sans ms",Font.PLAIN,24));
	lot.setFont(new Font("comic sans ms",Font.PLAIN,24));
	xit.setFont(new Font("comic sans ms",Font.PLAIN,24));
	bac.setFont(new Font("comic sans ms",Font.PLAIN,24));

	emp.setFont(new Font("comic sans ms",Font.PLAIN,24));
	epd.setFont(new Font("comic sans ms",Font.PLAIN,24));
	ead.setFont(new Font("comic sans ms",Font.PLAIN,24));
		
	setJMenuBar(mb);
	mb.add(adm);
	mb.add(dat);
	adm.add(lin);
	adm.add(lot);
	adm.add(xit);
	adm.add(bac);
	dat.add(emp);
	emp.add(epd);
	emp.add(ead);
		
	adm.setMnemonic(KeyEvent.VK_A);
	dat.setMnemonic(KeyEvent.VK_D);
	lin.setMnemonic(KeyEvent.VK_L);
	lot.setMnemonic(KeyEvent.VK_O);	
	xit.setMnemonic(KeyEvent.VK_X);
	bac.setMnemonic(KeyEvent.VK_B);
	emp.setMnemonic(KeyEvent.VK_E);
	epd.setMnemonic(KeyEvent.VK_P);
	ead.setMnemonic(KeyEvent.VK_A);
	


	

		epd.addActionListener(this);
	ead.addActionListener(this);
	lin.addActionListener(this);
	lot.addActionListener(this);
	xit.addActionListener(this);
	bac.addActionListener(this);
	emp.addActionListener(this);
	
	dat.setEnabled(false);
	lot.setEnabled(false);

	setVisible(true);

  }
  public static void main(String a[])
  {
 	new cms();
  }
  public void actionPerformed(ActionEvent e)
  {
	if(e.getSource()==lin)
	{
		new logo1(this);
	  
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
	if(e.getSource()==epd)
	{
		new EMP1();
	}
  	if(e.getSource()==ead)
	{
		new EMP2();
	}
	if(e.getSource()==bac)
	{
		dispose();
	}
		

	
     }		
}