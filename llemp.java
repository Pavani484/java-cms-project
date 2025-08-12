import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class llemp extends JFrame implements ActionListener
{
   JMenuBar mb;
    JMenu adm;
   JLabel l1,l2,l3,l4;
   JTextField t1,t2,t3,t4;
   JButton b1,b2,b3,b4,b5;
   GridBagConstraints gc;
   ResultSet rs;
  Connection con;
   public llemp()
  {
   try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	 con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery("	SELECT id, name, email,dname from emp1 join dep on emp1.did=dep.did  ");
	}
	catch(Exception e){}

JLabel image = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\wood1.jpg"));

setContentPane(image);
 setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
 setUndecorated(true);
 Dimension d=Toolkit.getDefaultToolkit().getScreenSize();
 setSize(800, 560);
 setLocation(d.width/4,d.height/4);
 setLayout(new GridBagLayout());
 gc=new GridBagConstraints();

 l1=new JLabel("Employee Id");
 l2=new JLabel("Employee Name");

l3=new JLabel("Email");

l4=new JLabel("Department");

 t1=new JTextField(10);
 t2=new JTextField(10);
t3=new JTextField(10);
 t4=new JTextField(10);


	b1=new JButton("first");
	b2=new JButton("next");
	b3=new JButton("previous");
	b4=new JButton("last");
	
	b5=new JButton("Close");

	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	b4.addActionListener(this);
	b5.addActionListener(this);


 adm=new JMenu("Employees Data");
 l1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t1.setFont(new Font("comic sans ms",Font.PLAIN,18));
t2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 t4.setFont(new Font("comic sans ms",Font.PLAIN,18));
 l4.setFont(new Font("comic sans ms",Font.PLAIN,18));

 adm.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b4.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b5.setFont(new Font("comic sans ms",Font.PLAIN,18));

 mb=new JMenuBar();
 mb.add(Box.createHorizontalGlue()); 
 mb.add(adm);
 mb.add(Box.createHorizontalGlue()); 
  
 setJMenuBar(mb);
        // JLabel imageLabel1 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\st1.png"));

 
 	b1.setMnemonic(KeyEvent.VK_F);
	b2.setMnemonic(KeyEvent.VK_N);
	b3.setMnemonic(KeyEvent.VK_P);
	b4.setMnemonic(KeyEvent.VK_L);

	b5.setMnemonic(KeyEvent.VK_C);
	addC(b5,11,1,2,1);
        addC(l1,1,1,1,1);
	 addC(t1,1,2,1,1);
	addC(l2,2,1,1,1);
        addC(t2,2,2,1,1);
 	addC(l3,3,1,1,1);
	 addC(t3,3,2,1,1);
	addC(l4,4,1,1,1);
        addC(t4,4,2,1,1);
 	

        addC(b1,5,1,1,1);
        addC(b2,5,2,1,1);
        addC(b3,6,1,1,1);
        addC(b4,6,2,1,1);
// mb.setBackground(Color.PINK);
 adm.setForeground(Color.BLUE);
 b1.setForeground(Color.BLACK);
 b2.setForeground(Color.BLACK);
  b3.setForeground(Color.BLACK);
 b4.setForeground(Color.BLACK);
b5.setForeground(Color.BLACK);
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
 new llemp();
}

	public void setData()throws Exception
	{						
	t1.setText(Integer.toString(rs.getInt(1)));
	t2.setText(rs.getString(2));
	t3.setText(rs.getString(3));
	t4.setText(rs.getString(4));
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
	
	if(e.getSource()==b5)
	{
		dispose();
	}
	
	    }



}