import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class stu1 extends JFrame implements ActionListener
{ 
   ResultSet rs;
  JButton b1,b2,b3,b4,b5,b6,b7,b8;
  JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9;
  JLabel l1,l2,l3,l4,l6,l7,l5,l8,l9;
  JComboBox jcb;
  Connection con;
  Statement st;
  GridBagConstraints gc;
   public stu1()
  {
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		/*try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
Connection con=DriverManager.getConnection("jdbc:oracle:thin@localhost:1521:xe","system","2006");	
Statement st =con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery(" ");
	   }catch(Exception e){}
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		*/

	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
	Dimension g= Toolkit.getDefaultToolkit().getScreenSize();
	setSize(g.width/2,g.height/2);
	setLocation(g.width/4,g.height/4);
   	l1=new JLabel("Student ID");
	l2=new JLabel("Student Name");
	l3=new JLabel("Course");
	l4=new JLabel("Major/Minor");
	l5=new JLabel("GPA/Grades");
	l6=new JLabel("Attendence");
	l7=new JLabel("Joining date");
	l8=new JLabel("Fee");
	l9=new JLabel("previous Qualification");
	t1=new JTextField(10);
	t2=new JTextField(10);
	t3=new JTextField(10);
	t4=new JTextField(10);
	t5=new JTextField(10);
	t6=new JTextField(10);
	t7=new JTextField(10);
	t8=new JTextField(10);
	t9=new JTextField(10);
	
	
	b1=new JButton("first");
	b2=new JButton("next");
	b3=new JButton("previous");
	b4=new JButton("last");
	b5=new JButton("new");
	b6=new JButton("modify");
	b7=new JButton("delete");
ImageIcon ei=new ImageIcon("C:\\Users\\PAVANI\\Pictures\\619539_close_delete_dismiss_exit_cancel_icon.png");
	
	b8=new JButton("exit",ei);
 	l1.setForeground(Color.BLUE); 
	l2.setForeground(Color.BLUE);
	l3.setForeground(Color.BLUE); 
	l4.setForeground(Color.BLUE); 
	l5.setForeground(Color.BLUE);
	l6.setForeground(Color.BLUE); 
	l7.setForeground(Color.BLUE); 
	l8.setForeground(Color.BLUE);
	l9.setForeground(Color.BLUE); 
	

	
	t1.setForeground(Color.BLUE); 
	t2.setForeground(Color.BLUE);
	t3.setForeground(Color.BLUE);
	t4.setForeground(Color.BLUE); 
	t5.setForeground(Color.BLUE);
	t6.setForeground(Color.BLUE);
	t7.setForeground(Color.BLUE); 
	t8.setForeground(Color.BLUE);
	t9.setForeground(Color.BLUE);

	
 	b1.setForeground(Color.BLUE); 
	b2.setForeground(Color.BLUE); 
	b3.setForeground(Color.BLUE); 
	b4.setForeground(Color.BLUE);
 	b5.setForeground(Color.BLUE); 
	b6.setForeground(Color.BLUE); 
	b7.setForeground(Color.BLUE); 
	b8.setForeground(Color.BLUE);
	 
 
	l1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l3.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l5.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l6.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l8.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l9.setFont(new Font("comic sans ms",Font.PLAIN,24));



	t1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t3.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t5.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t6.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t8.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t9.setFont(new Font("comic sans ms",Font.PLAIN,24));

	
 	b1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b2.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b3.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b5.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b6.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b8.setFont(new Font("comic sans ms",Font.PLAIN,24)); 

 	b1.setMnemonic(KeyEvent.VK_F);
	b2.setMnemonic(KeyEvent.VK_N);
	b3.setMnemonic(KeyEvent.VK_P);
	b4.setMnemonic(KeyEvent.VK_L);
	b5.setMnemonic(KeyEvent.VK_W); 
	b6.setMnemonic(KeyEvent.VK_M);
	b7.setMnemonic(KeyEvent.VK_D);
	b8.setMnemonic(KeyEvent.VK_E);

	addC(l1,1,1,2,1);
	addC(t1,1,3,2,1);
	addC(l2,2,1,2,1);
 	addC(t2,2,3,2,1);
	addC(l3,3,1,2,1);
	addC(t3,3,3,2,1);
	addC(l4,4,1,2,1);
	addC(t4,4,3,2,1);
	addC(l5,5,1,2,1);
	addC(t5,5,3,2,1);
	addC(l6,6,1,2,1);
	addC(t6,6,3,2,1);
	addC(l7,7,1,2,1);
	addC(t7,7,3,2,1);
	addC(l8,8,1,2,1);
	addC(t8,8,3,2,1);
	addC(l9,9,1,2,1);
	addC(t9,9,3,2,1);

	
	addC(b1,10,1,1,1);
	addC(b2,10,2,1,1);
	addC(b3,10,3,1,1);
	addC(b4,10,4,1,1);
	addC(b5,11,1,1,1);
	addC(b6,11,2,1,1);
	addC(b7,11,3,1,1);
	addC(b8,11,4,1,1);

	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	b4.addActionListener(this);
	b5.addActionListener(this);
	b6.addActionListener(this);
	b7.addActionListener(this);
	b8.addActionListener(this);

	//t1.setEditable(false);
	//textsEditable(false);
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
		new stu1();
	}
	public void actionPerformed(ActionEvent e)
	{

	}

}