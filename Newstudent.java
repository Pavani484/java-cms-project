import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class Newstudent extends JDialog implements ActionListener
{
   JLabel luser,lpwd2,lpwd1;
   JTextField t1,t2,t3;
   JButton b,b1;
   GridBagConstraints gc;
   
   public Newstudent()
  {
	super(new JFrame(),"",true);
	
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	
	Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
 	setSize(d.width/2,d.height/2);
	setLocation(d.width/4,d.height/4);
 	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
  	luser=new JLabel("User Name");
	lpwd1=new JLabel("Password");
	lpwd2=new JLabel("Confirm Password");
	t1=new JTextField(10);
	t2=new JTextField(10);
	t3=new JTextField(10);
	b=new JButton("Create");
	b1=new JButton("Cancel");
	b.addActionListener(this);
	b1.addActionListener(this);
	 luser.setFont(new Font("comic sans ms",Font.PLAIN,24));
	lpwd1.setFont(new Font("comic sans ms",Font.PLAIN,24));
	lpwd2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t1.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t3.setFont(new Font("comic sans ms",Font.PLAIN,24));
	b.setFont(new Font("comic sans ms",Font.PLAIN,24));
	b1.setFont(new Font("comic sans ms",Font.PLAIN,24));
	luser.setForeground(Color.ORANGE);
	lpwd1.setForeground(Color.ORANGE);
	lpwd2.setForeground(Color.ORANGE);
	b.setMnemonic(KeyEvent.VK_C);
	b1.setMnemonic(KeyEvent.VK_A);
        addC(luser,1,1,1,1);
	addC(lpwd1,2,1,1,1);
	addC(lpwd2,3,1,1,1);
        addC(t1,1,2,1,1);
        addC(t2,2,2,1,1);
        addC(t3,3,2,1,1);
        addC(b,4,1,1,1);
          addC(b1,4,2,1,1); 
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
   public static void main(String a[])
	{
 new Newstudent();
	}
    public void actionPerformed(ActionEvent e)
    {
	if(e.getSource()==b1)
	{
	    dispose();
	}
	if(e.getSource()==b)
	{
	String s1,s2,s3;
	s1=t1.getText();
	s2=t2.getText();
	s3=t3.getText();
	if(s2.equals(s3))
	{
		try{
		PreparedStatement pst=DataCon.con.prepareStatement("insert into spw values(?,?)");
		pst.setString(1,s1);
		pst.setString(2,s2);
		pst.executeUpdate();
		DataCon.con.commit();
		dispose();
		}catch(Exception ee)
		{
JOptionPane.showMessageDialog(null,"Data not updated in db","Information",JOptionPane.INFORMATION_MESSAGE);
		}	
	}
	else
	{
JOptionPane.showMessageDialog(null,"ConfirmPasswordWrong","Information",JOptionPane.INFORMATION_MESSAGE);
	 t2.setText("");
	 t3.setText("");
	 t2.requestFocus();
	}
	}
     }
}
