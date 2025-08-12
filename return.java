import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class ret extends JFrame implements ActionListener
{
   
   JLabel l1,l2,l3,l4,l5,l6,l7;
   JTextField t1,t2,t3,t4,t5,t6,t7;
   JButton b1,b2;
      GridBagConstraints gc;
   ResultSet rs;
  Connection con;
   public ret()
  {
JLabel image = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\wood1.jpg"));

setContentPane(image);
 setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
 setUndecorated(true);
 Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
 setSize(800,560);
 setLocation(d.width/4,d.height/4);
 setLayout(new GridBagLayout());
 gc=new GridBagConstraints();


 l1=new JLabel("Student Id");
 l2=new JLabel("Student Name");
l3=new JLabel("Book Id");
l4=new JLabel("Book Name");
l5=new JLabel("Email");
l6=new JLabel("Issue Date");
l7=new JLabel("Return Date");


 t1=new JTextField(10);
 t2=new JTextField(10);
t3=new JTextField(10);
 t4=new JTextField(10);
t5=new JTextField(10);
t6=new JTextField(10);
t7=new JTextField(10);
b1=new JButton("Return");
b2=new JButton("Cancel");
 l1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l4.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l5.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l6.setFont(new Font("comic sans ms",Font.PLAIN,18));
  l7.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t1.setFont(new Font("comic sans ms",Font.PLAIN,18));
t2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t7.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t4.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t5.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t6.setFont(new Font("comic sans ms",Font.PLAIN,18));
b1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b2.setFont(new Font("comic sans ms",Font.PLAIN,18));
   	b1.setMnemonic(KeyEvent.VK_I);
	b2.setMnemonic(KeyEvent.VK_C);
        addC(l1,1,1,1,1);
	 addC(t1,1,2,1,1);
	addC(l2,2,1,1,1);
        addC(t2,2,2,1,1);
 	addC(l3,3,1,1,1);
	 addC(t3,3,2,1,1);
	addC(l4,4,1,1,1);
        addC(t4,4,2,1,1);
 	addC(l5,5,1,1,1);
	 addC(t5,5,2,1,1);
	addC(l6,6,1,1,1);
        addC(t6,6,2,1,1);
 	addC(l7,7,1,1,1);
	 addC(t7,7,2,1,1);
        addC(b1,8,1,1,1);
        addC(b2,8,2,1,1);
 b1.setForeground(Color.BLACK);
 b2.setForeground(Color.BLACK);
b1.addActionListener(this);
b2.addActionListener(this);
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
 new  ret();
}
public void  actionPerformed(ActionEvent e)
{

}
}
