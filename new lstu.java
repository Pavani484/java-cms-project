import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class newlstu extends JFrame implements ActionListener
{
   JMenuBar mb;
    JMenu adm;
   JLabel l1,l2,l3,l4,l5,l6,l7,l8;
   JTextField t1,t2,t3,t4,t5,t6,t7,t8;
   JButton b1,b2;
   GridBagConstraints gc;
   ResultSet rs;
  Connection con;
   public newlstu()
  {
   try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	 con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery(" select sid,sname,sfname,smname,semail,smobile,saddress from lib");
	}
	catch(Exception e){}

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

b1=new JButton("save");
b2=new JButton("cancel");

	b1.addActionListener(this);
	b2.addActionListener(this);
	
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
 t8.setFont(new Font("comic sans ms",Font.PLAIN,18));
 adm.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b2.setFont(new Font("comic sans ms",Font.PLAIN,18));


 mb=new JMenuBar();
 mb.add(Box.createHorizontalGlue()); 
 mb.add(adm);
 mb.add(Box.createHorizontalGlue()); 
  
 setJMenuBar(mb);
         JLabel imageLabel1 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\st1.png"));

 
 	b1.setMnemonic(KeyEvent.VK_S);
	b2.setMnemonic(KeyEvent.VK_C);
	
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
			jcb=new JComboBox();
		jcb.setFont(new Font("comic sans ms",Font.PLAIN,24));
		remove(t7);
		addC(jcb,7,1,1,1);
		try{
		Statement st1=DataCon.con.createStatement();
		ResultSet rs1=st1.executeQuery("select max(sid) from slib");
		rs1.next();
		int id=rs1.getInt(1);
		id++;
		
		}catch(Exception ee){System.out.println();}
		}



       // mb.setBackground(Color.PINK);
 adm.setForeground(Color.BLUE);
 b1.setForeground(Color.BLACK);
 b2.setForeground(Color.BLACK);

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
 new  newlstu();
}*/

		public void textsEditable(boolean b)
	{
		t2.setEditable(b);
		t3.setEditable(b);
		t4.setEditable(b);
		t5.setEditable(b);
		t6.setEditable(b);
		t7.setEditable(b);
	}
  		public void buttonsEnable(boolean b)
	{
 		b1.setEnabled(b);
		b2.setEnabled(b);
		
	}

    	public void actionPerformed(ActionEvent e)
  	  {
	if(e.getSource()==b2)
	{
		try{
   		PreparedStatement pst1=DataCon.con.prepareStatement("select sid from branch where bname=?");
		pst1.setString(1, jcb.getSelectedItem().toString());
		ResultSet rs1=pst1.executeQuery();
		rs1.next();
		int pid=rs1.getInt("PID");
		PreparedStatement pst=DataCon.con.prepareStatement("insert into slib values(?,?,?,?,?,?,?,?)");
		pst.setInt(1,Integer.parseInt(t1.getText()));
		pst.setString(2,t2.getText());
		pst.setString(3,t3.getText());
		pst.setString(4,t4.getText());
		pst.setString(5,t5.getText());
		pst.setString(6,t6.getText());
		pst.setInt(7,Integer.parseInt(t7.getText()));
		pst.setString(8,t8.getText());					
		pst.executeUpdate();
		DataCon.con.commit();
		}catch(Exception ee){ee.printStackTrace();}
		   	
			remove(jcb);	
			addC(t6,6,3,2,1);
		}
	
	    }



}