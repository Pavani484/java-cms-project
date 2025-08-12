import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


class ADMIN extends JDialog implements ActionListener
{
 JMenuBar mb;
 JMenu adm;
 JLabel luser,lpwd;
 JTextField t1,t2;
 JButton b1,b2;
 GridBagConstraints gc;
 lm p;
 public ADMIN(lm p)
{
super(new Frame(),"",true);
this.p=p;
 setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
 Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
setUndecorated(true);
 setSize(800,567);
 setLocation(d.width/4,d.height/4);
 setTitle("LOGIN FORM");  
JLabel image = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\wood1.jpg"));
//JLabel image = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\lllo5.jpg"));
ImageIcon ri=new ImageIcon("C:\\Users\\PAVANI\\Documents\\reset.png");
ImageIcon li=new ImageIcon("C:\\Users\\PAVANI\\Documents\\lo.png");
 JLabel imageLabel1 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\lo2.png"));
setContentPane(image);
 setLayout(new GridBagLayout());		
 gc=new GridBagConstraints();		
 setBackground(Color.PINK);
 luser=new JLabel("USERNAME");
 lpwd=new JLabel("PASSWORD");
 t1=new JTextField(10);
 t2=new JTextField(10);
 b1=new JButton("LOGIN",li);
 b2=new JButton("RESET",ri);
 
 adm=new JMenu("ADMIN LOGIN FORM");
 
 luser.setFont(new Font("comic sans ms",Font.PLAIN,18));
 lpwd.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 adm.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b2.setFont(new Font("comic sans ms",Font.PLAIN,18));
getContentPane().setBackground(Color.PINK);
 mb=new JMenuBar();
 mb.add(Box.createHorizontalGlue()); 
 mb.add(adm);
 mb.add(Box.createHorizontalGlue()); 
 setJMenuBar(mb);
 addC(luser,1,1,1,1);
 addC(t1,1,2,1,1);
 addC(lpwd,2,1,1,1);
 addC(t2,2,2,1,1);
 addC(b1,3,1,1,1);
 addC(b2,3,2,1,1);
addC(imageLabel1,0,1,1,1);
 mb.setBackground(Color.ORANGE);
 adm.setForeground(Color.BLACK);
 luser.setForeground(Color.BLACK);
 lpwd.setForeground(Color.BLACK);
 b1.setForeground(Color.BLACK);
 b2.setForeground(Color.BLACK);
 b1.addActionListener(this);
 b2.addActionListener(this);
 b1.setMnemonic(KeyEvent.VK_L);
 b2.setMnemonic(KeyEvent.VK_R);
 setVisible(true);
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
/*public static void main(String a[])
{
 new ADMIN();
}*/
public void actionPerformed(ActionEvent e)
{
if(e.getSource()==b1)
	{
		String sun,spw;
		sun=t1.getText();
		spw=t2.getText();
	if(sun.equals("admin"))
	{
	if(spw.equals("admin@123"))
	{
			p.b7.setEnabled(true);	
			p.b1.setEnabled(true);
			p.b2.setEnabled(true);
			p.b4.setEnabled(true);
			p.b8.setEnabled(true);
			p.b.setEnabled(false);	
			//p.b5.setEnabled(true);
 	 	 dispose();
				
	}
	else
   JOptionPane.showMessageDialog(null,"wrongpassword","ERROR",JOptionPane.INFORMATION_MESSAGE);
	}
	else
   JOptionPane.showMessageDialog(null,"wrongusername","ERROR",JOptionPane.INFORMATION_MESSAGE);
	}
	if(e.getSource()==b2)
	{
	t1.setText("");
	t2.setText("");
	t1.requestFocus();
	}


}

}