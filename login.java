import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class login extends JFrame implements ActionListener,KeyListener,FocusListener
{
	GridBagConstraints gc;
	JButton b1,b2,b3;
	JTextField un,pw;
	JLabel l1,l2,l3;
	 public login()
	{
	
	Dimension g= Toolkit.getDefaultToolkit().getScreenSize();
	getContentPane().setBackground(Color.CYAN);
	setSize(g.width/2,g.height/2);
	setLocation(g.width/4,g.height/4);
	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
	un=new JTextField(10);
	pw=new JTextField(10);
	l1=new JLabel("          Login Form");
   	l2=new JLabel("USER NAME");
	l3=new JLabel("PASSWORD");
 	b2=new JButton("Reset");
	b1=new JButton("Submit");
	b3=new JButton("Close");
	
	addC(l1,1,1,1,1);
	addC(l2,2,1,1,1);
	addC(un,2,2,1,1);
	addC(l3,3,1,1,1);
	addC(pw,3,2,1,1);
	addC(b1,4,1,1,1);
	addC(b2,4,2,1,1);
	addC(b3,4,3,1,1);

	l1.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l2.setFont(new Font("comic sans ms",Font.PLAIN,20));
	l3.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b1.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b2.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b3.setFont(new Font("comic sans ms",Font.PLAIN,20));
	un.setFont(new Font("comic sans ms",Font.PLAIN,20));
	pw.setFont(new Font("comic sans ms",Font.PLAIN,20));
	
	l1.setForeground(Color.BLACK);
	l2.setForeground(Color.BLACK);
	l3.setForeground(Color.BLACK);	
	b1.setForeground(Color.BLACK);
	b2.setForeground(Color.BLACK);
	un.setForeground(Color.GRAY);
	pw.setForeground(Color.GRAY);
	 
	//b1.setMnemonic(KeyEvent.VK_S);

	/*
	b1.setMnemonic('S');
	b2.setMnemonic('R');
	b3.setMnemonic('C');
		*/
	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	un.addKeyListener(this);
	pw.addKeyListener(this);
	un.addFocusListener(this);
	pw.addFocusListener(this);
	b1.setEnabled(false);
	setVisible(true);
	}
 	public void addC(Component cc,int r,int c,int h,int w)
	{
	gc.gridx=c;
	gc.gridy=r;
	gc.gridwidth=c;
	gc.gridheight=h;
	gc.fill=gc.BOTH;
	add(cc,gc);
	}
	public static void main(String a[])
	{
	new login();
	}
	public void actionPerformed(ActionEvent e)
	{
	if(e.getSource()==b1)
	{
		String sun,spw;
		sun=un.getText();
		spw=pw.getText();
	if(sun.equals("sgdccms"))
	{
	if(spw.equals("sgdc@123"))
	{
		 new CMS1();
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
	un.setText("");
	pw.setText("");
	un.requestFocus();
	}
	if(e.getSource()==b3)
 	{
	 new cms();
	 dispose();
	}
	}
	 public void keyPressed(KeyEvent e){}
       public void keyTyped(KeyEvent e){}
	public void keyReleased(KeyEvent e)
       {
 	if(un.getText().length()>4 && pw.getText().length()>5)
          b1.setEnabled(true);
         else
	b1.setEnabled(false);

     }
  public void focusLost(FocusEvent e)
  {
  }
  public void focusGained(FocusEvent e)
  {
	if(e.getSource()==un)
           un.selectAll();
	if(e.getSource()==pw)
           pw.selectAll();

   }
}
