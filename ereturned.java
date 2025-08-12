import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.sql.Date;
public class ereturned extends JFrame implements ActionListener
{
   
   JLabel l1,l2,l3,l4,l5,l6,l7,l8;
   JTextField t1,t2,t3,t4,t5,t6,t7,t8;
   JButton b1,b2,b3,b4,b5;
      GridBagConstraints gc;
   ResultSet rs;
	Statement st;
  Connection con;
   public ereturned()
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


 l1=new JLabel("Employee Id");
 l2=new JLabel("Employee Name");
l3=new JLabel("Book Id");
l4=new JLabel("Book Name");
l5=new JLabel("Email");
l6=new JLabel("Issue Date");
l7=new JLabel("Return Date");
l8=new JLabel("Returned");

 t1=new JTextField(10);
 t2=new JTextField(10);
t3=new JTextField(10);
 t4=new JTextField(10);
t5=new JTextField(10);
t6=new JTextField(10);
t7=new JTextField(10);
t8=new JTextField(10);
b1=new JButton("first");
b2=new JButton("next");
b3=new JButton("previous");
b4=new JButton("last");
b5=new JButton("Cancel");


 l1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l4.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l5.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l6.setFont(new Font("comic sans ms",Font.PLAIN,18));
  l7.setFont(new Font("comic sans ms",Font.PLAIN,18));
l8.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t1.setFont(new Font("comic sans ms",Font.PLAIN,18));
t2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t7.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t4.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t5.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t6.setFont(new Font("comic sans ms",Font.PLAIN,18));
t8.setFont(new Font("comic sans ms",Font.PLAIN,18));
b1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b2.setFont(new Font("comic sans ms",Font.PLAIN,18));
b3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b4.setFont(new Font("comic sans ms",Font.PLAIN,18));
b5.setFont(new Font("comic sans ms",Font.PLAIN,18));
   	b1.setMnemonic(KeyEvent.VK_F);
	b2.setMnemonic(KeyEvent.VK_N);
	b3.setMnemonic(KeyEvent.VK_P);
	b4.setMnemonic(KeyEvent.VK_L);
	b5.setMnemonic(KeyEvent.VK_C);
	
	
	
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
        addC(l8,8,1,1,1);
        addC(t8,8,2,1,1);
	addC(b1,9,1,1,1);
        addC(b2,9,2,1,1);
	addC(b3,10,1,1,1);
        addC(b4,10,2,1,1);
	addC(b5,11,2,2,1);
 b1.setForeground(Color.BLACK);
 b2.setForeground(Color.BLACK);
b3.setForeground(Color.BLACK);
 b4.setForeground(Color.BLACK);
b5.setForeground(Color.BLACK);


b1.addActionListener(this);
b2.addActionListener(this);
b3.addActionListener(this);
b4.addActionListener(this);
b5.addActionListener(this);
try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery(" select employeeId,employeename,bookId,bookname,eemail,issue,due,returned from eret");
	}
	catch(Exception e){}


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
 new  ereturned();
}
public void setData()throws Exception
	{						
	t1.setText(Integer.toString(rs.getInt(1)));
	t2.setText(rs.getString(2));
	t3.setText(Integer.toString(rs.getInt(3)));
	t4.setText(rs.getString(4));
	t5.setText(rs.getString(5));
	t6.setText(rs.getString(6));
	t7.setText(rs.getString(7));
	t8.setText(rs.getString(8));
	}



public void  actionPerformed(ActionEvent e)
{
	try{
	 	if(e.getSource()==b1)
 	{
		rs.first();
		setData();		
	}
 	if(e.getSource()==b2)
 	{
			rs.next();
		setData();
				
	}
 	if(e.getSource()==b3)
 	{
		rs.previous();
		setData();
				
	}
 	if(e.getSource()==b4)
 	{

		rs.last();
		setData();		
	}

		if(e.getSource()==b5)
		{
			dispose();
		}
      	}catch(Exception ee)
		{
  JOptionPane.showMessageDialog(null,"No More Data Found","Information",JOptionPane.INFORMATION_MESSAGE);

		}	
}
}
