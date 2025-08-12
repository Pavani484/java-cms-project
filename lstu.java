import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class lstu extends JDialog implements ActionListener
{
   JMenuBar mb;
    JMenu adm;
   JLabel l1,l2,l3,l4,l5,l6,l7,l8;
   JTextField t1,t2,t3,t4,t5,t6,t7,t8;
   JButton b1,b2,b3,b4,b6;
   GridBagConstraints gc;
   ResultSet rs;
  Connection con;

   public lstu()
  {

   try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	 con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery(" select id, ssname,fn,mn,semail,bname,scon,ca from student2 join branch on student2.bid=branch.bid");
	}
	catch(Exception e){}
//JLabel image = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\wood11.jpg"));
        JLabel image = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\wood1.jpg"));
setContentPane(image);
 setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
 setUndecorated(true);
 Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
 setSize(800, 560);
 setLocation(d.width/4,d.height/4);
 setLayout(new GridBagLayout());
 gc=new GridBagConstraints();

 l1=new JLabel("Student Id");
 l2=new JLabel("Student Name");
l3=new JLabel("Father Name");
l4=new JLabel("Mother Name");
l5=new JLabel("Email");
l6=new JLabel("Branch");
l7=new JLabel("Mobile no.");
l8=new JLabel("Address");
 t1=new JTextField(10);
 t2=new JTextField(10);
t3=new JTextField(10);
 t4=new JTextField(10);
t5=new JTextField(10);
 t6=new JTextField(10);
t7=new JTextField(10);
t8=new JTextField(10);
		
ImageIcon fi=new ImageIcon("C:\\Users\\PAVANI\\Pictures\\a.png");
	ImageIcon ni=new ImageIcon("C:\\Users\\PAVANI\\Documents\\ne.png");
	ImageIcon ei=new ImageIcon("C:\\Users\\PAVANI\\Pictures\\619539_close_delete_dismiss_exit_cancel_icon.png");
	ImageIcon pi=new ImageIcon("C:\\Users\\PAVANI\\Documents\\emp1.png");
	ImageIcon li=new ImageIcon("C:\\Users\\PAVANI\\Documents\\lll.png");
	

	b1=new JButton("first",fi);
	b2=new JButton("next",ni);
	b3=new JButton("previous",pi);
	b4=new JButton("last",li);
	
	b6=new JButton("Close",ei);

	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	b4.addActionListener(this);
	b6.addActionListener(this);

 adm=new JMenu("Student Login Form");
 l1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l4.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l5.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l6.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l8.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l7.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t1.setFont(new Font("comic sans ms",Font.PLAIN,18));
t2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t7.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t4.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t5.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t6.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t7.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t8.setFont(new Font("comic sans ms",Font.PLAIN,18));
 adm.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b4.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b6.setFont(new Font("comic sans ms",Font.PLAIN,18));
 mb=new JMenuBar();
 mb.add(Box.createHorizontalGlue()); 
 mb.add(adm);
 mb.add(Box.createHorizontalGlue()); 
  
 setJMenuBar(mb);
         JLabel imageLabel1 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\st1.png"));

 
 	b1.setMnemonic(KeyEvent.VK_F);
	b2.setMnemonic(KeyEvent.VK_N);
	b3.setMnemonic(KeyEvent.VK_P);
	b4.setMnemonic(KeyEvent.VK_L);
	b6.setMnemonic(KeyEvent.VK_B);
	addC(imageLabel1,0,1,1,1);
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
	addC(b6,11,1,2,1);
// mb.setBackground(Color.PINK);
 adm.setForeground(Color.BLUE);
 b1.setForeground(Color.BLACK);
 b2.setForeground(Color.BLACK);
  b3.setForeground(Color.BLACK);
 b4.setForeground(Color.BLACK);
 b6.setForeground(Color.BLACK);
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
 new lstu();
}

	  	public void setData()throws Exception
	{						
	t1.setText(Integer.toString(rs.getInt(1)));
	t2.setText(rs.getString(2));
	t3.setText(rs.getString(3));
	t4.setText(rs.getString(4));
	t5.setText(rs.getString(5));
	t6.setText(rs.getString(6));
	t7.setText(Integer.toString(rs.getInt(7)));
	t8.setText(rs.getString(8));
	}
	
    	public void actionPerformed(ActionEvent e)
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
	}
	catch(Exception ee)
	{
JOptionPane.showMessageDialog(null," No More Data not Found","Information",JOptionPane.INFORMATION_MESSAGE);	
	}
	if(e.getSource()==b6)
	{
		dispose();
	}
	
	    }



}