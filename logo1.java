import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class logo1 extends JDialog implements ActionListener
{
   JMenuBar mb;
    JMenu adm;
   JLabel luser,lpwd;
   JTextField t1,t2;
   JButton b1,b2,b3;
   GridBagConstraints gc;
   cms p;
   public logo1(cms p)
  {
super(new Frame(),"",true);
this.p=p;
 setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
 setUndecorated(true);
getContentPane().setBackground(Color.PINK);
 Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
 setSize(d.width/2,d.height/2);
 setLocation(d.width/4,d.height/4);
 setLayout(new GridBagLayout());
 gc=new GridBagConstraints();
 luser=new JLabel("USERNAME");
 lpwd=new JLabel("PASSWORD");
 t1=new JTextField(10);
 t2=new JTextField(10);
//JPasswordField t2 = new JPasswordField();
//	t2.setEchoChar('*');
	b1=new JButton("Login");
	b2=new JButton("Reset");
	b3=new JButton("Close");

	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	
 adm=new JMenu("Admin Login Form");
 luser.setFont(new Font("comic sans ms",Font.PLAIN,18));
 lpwd.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 adm.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b3.setFont(new Font("comic sans ms",Font.PLAIN,18));


 mb=new JMenuBar();
 mb.add(Box.createHorizontalGlue()); 
 mb.add(adm);
 mb.add(Box.createHorizontalGlue()); 
  
 setJMenuBar(mb);
         JLabel imageLabel1 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\e1.png"));

 
 	b1.setMnemonic(KeyEvent.VK_L);
	b2.setMnemonic(KeyEvent.VK_R);
	b3.setMnemonic(KeyEvent.VK_C);
	
	addC(imageLabel1,0,1,1,1);
        addC(luser,1,1,1,1);
	addC(lpwd,2,1,1,1);
        addC(t1,1,2,1,1);
        addC(t2,2,2,1,1);
        addC(b1,3,1,1,1);
        addC(b2,3,2,1,1);
        addC(b3,4,1,2,1);


 
 mb.setBackground(Color.PINK);


 
 adm.setForeground(Color.CYAN);
 b1.setForeground(Color.BLACK);
 b2.setForeground(Color.BLACK);
  b3.setForeground(Color.BLACK);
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


    public void actionPerformed(ActionEvent e)
    {
	if(e.getSource()==b1)
	{
		try{
		String un=t1.getText();
		String pw1=t2.getText();
		PreparedStatement st=DataCon.con.prepareStatement("select pwd from customers where userid=?");
		st.setString(1,un);
	ResultSet rs=st.executeQuery();
		rs.next();
		String pw2=rs.getString(1);
		if(pw1.equals(pw2))
		{
			p.lot.setEnabled(true);	
			p.dat.setEnabled(true);
			p.lin.setEnabled(false);	
			p.xit.setEnabled(false);
			dispose();
		}
		else
		{
  JOptionPane.showMessageDialog(null,"passwordwrong","Error",JOptionPane.INFORMATION_MESSAGE);

		}
		}catch(Exception ee)
		{
  JOptionPane.showMessageDialog(null,"User not found","Error",JOptionPane.ERROR_MESSAGE);
		}
	}
	if(e.getSource()==b2)
	{
	  t1.setText("");
 	t2.setText("");
	t1.requestFocus();
	}
	if(e.getSource()==b3)
	{
	  dispose();
	}
	
	
		
    }



}