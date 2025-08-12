import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.io.*;
import javax.imageio.ImageIO;
import java.text.SimpleDateFormat;
import java.sql.Date;

public class EMP1 extends JFrame implements ActionListener
{ 
   ResultSet rs;
  JButton b1,b2,b3,b4,b5,b6,b7,b8,b;
  JTextField t1,t2,t3,t4,t5,t6,t7;
  JLabel l1,l2,l3,l4,l6,l7,l5;
  JComboBox jcb,jcb1;
  Connection con;
  Statement st;
  GridBagConstraints gc;
   public EMP1()
  {


		try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery(" SELECT eid, ename, edob, gen, ea, ec, nation  from emp join person on emp.gender=person.pid join na on emp.nid=na.nid");
	}
	catch(Exception e){}
	
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	try{	
	 Image img = ImageIO.read(new File("C:\\Users\\PAVANI\\Documents\\employee1.png"));
	ImageIcon icon = new ImageIcon(img.getScaledInstance(1520,1084, Image.SCALE_SMOOTH));
                JLabel background = new JLabel(icon);
	setContentPane(background);
                setLayout(new BorderLayout());

	 setExtendedState(JFrame.MAXIMIZED_BOTH);  
                setUndecorated(true);  
                
	}catch(Exception e){}
	
	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
	Dimension g= Toolkit.getDefaultToolkit().getScreenSize();
	setSize(g.width/2,g.height/2);
	setLocation(g.width/4,g.height/4);
   	l1=new JLabel("Emp ID");
	l2=new JLabel("Emp Name");
	l3=new JLabel("Date of Birth(DD/MM/YYYY)");
	l4=new JLabel("gender");
	l5=new JLabel("Address");
	l6=new JLabel("Contact no.");
	l7=new JLabel("Nationality");
	t1=new JTextField(10);
	t2=new JTextField(10);
	t3=new JTextField(10);		
	t4=new JTextField(10);
	t5=new JTextField(10);
	t6=new JTextField(10);
	t7=new JTextField(10);
	ImageIcon fi=new ImageIcon("C:\\Users\\PAVANI\\Pictures\\a.png");
	ImageIcon ni=new ImageIcon("C:\\Users\\PAVANI\\Documents\\ne.png");
	ImageIcon ei=new ImageIcon("C:\\Users\\PAVANI\\Pictures\\619539_close_delete_dismiss_exit_cancel_icon.png");
	ImageIcon pi=new ImageIcon("C:\\Users\\PAVANI\\Documents\\emp1.png");
	ImageIcon li=new ImageIcon("C:\\Users\\PAVANI\\Documents\\lll.png");
	ImageIcon nei=new ImageIcon("C:\\Users\\PAVANI\\Documents\\nen1.jpg");
	ImageIcon mi=new ImageIcon("C:\\Users\\PAVANI\\Documents\\mod1.jpg");
	ImageIcon di=new ImageIcon("C:\\Users\\PAVANI\\Documents\\delete1.png");
	
	b=new JButton("Back");
	b1=new JButton("first",fi);
	b2=new JButton("next",ni);
	b3=new JButton("previous",pi);
	b4=new JButton("last",li);
	b5=new JButton("new",nei);
	b6=new JButton("modify",mi);
	b7=new JButton("delete",di);
	b8=new JButton("exit",ei);
 	 
	l1.setForeground(Color.BLACK);
	l2.setForeground(Color.BLACK);
	l3.setForeground(Color.BLACK);
	l4.setForeground(Color.BLACK); 	
	l5.setForeground(Color.BLACK);
	l6.setForeground(Color.BLACK);
	l7.setForeground(Color.BLACK);

	t1.setForeground(Color.BLACK);
	t2.setForeground(Color.BLACK);
	t3.setForeground(Color.BLACK);
	t4.setForeground(Color.BLACK); 
	t5.setForeground(Color.BLACK);
	t6.setForeground(Color.BLACK);
	t7.setForeground(Color.BLACK);

 	b1.setForeground(Color.BLACK); 
	b2.setForeground(Color.BLACK); 
	b3.setForeground(Color.BLACK); 
	b4.setForeground(Color.BLACK);
 	b5.setForeground(Color.BLACK); 
	b6.setForeground(Color.BLACK); 
	b7.setForeground(Color.BLACK); 
	b8.setForeground(Color.BLACK);
	b.setForeground(Color.BLACK);

	 
	l1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l3.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l5.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l6.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 

	t1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t3.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t5.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t6.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 

 	b1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b2.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b3.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b5.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b6.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b8.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	

 	b1.setMnemonic(KeyEvent.VK_F);
	b2.setMnemonic(KeyEvent.VK_N);
	b3.setMnemonic(KeyEvent.VK_P);
	b4.setMnemonic(KeyEvent.VK_L);
	b5.setMnemonic(KeyEvent.VK_W); 
	b6.setMnemonic(KeyEvent.VK_M);
	b7.setMnemonic(KeyEvent.VK_D);
	b8.setMnemonic(KeyEvent.VK_E);
	b.setMnemonic(KeyEvent.VK_B);

	addC(b,0,4,1,1);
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

	addC(b1,8,1,1,1);
	addC(b2,8,2,1,1);
	addC(b3,8,3,1,1);
	addC(b4,8,4,1,1);
	addC(b5,9,1,1,1);
	addC(b6,9,2,1,1);
	addC(b7,9,3,1,1);
	addC(b8,9,4,1,1);
	
	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	b4.addActionListener(this);
	b5.addActionListener(this);
	b6.addActionListener(this);
	b7.addActionListener(this);
	b8.addActionListener(this);
	b.addActionListener(this);
	t1.setEditable(false);
	textsEditable(false);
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
		new EMP1();
	}
	
	public void textsEditable(boolean b)
	{
		t2.setEditable(b);
		t3.setEditable(b);
		t4.setEditable(b);
		t5.setEditable(b);
		t6.setEditable(b);
		t7.setEditable(b);
	}
  	public void setData()throws Exception
	{						
	t1.setText(Integer.toString(rs.getInt(1)));
	t2.setText(rs.getString(2));
	t3.setText(rs.getString(3));
	t4.setText(rs.getString(4));
	t5.setText(rs.getString(5));
	t6.setText(Integer.toString(rs.getInt(6)));
	t7.setText(rs.getString(7));
	}
	public void ClearTexts(boolean b)
	{
 	 	t2.setText("");
 	 	t3.setText("");
 	 	t4.setText("");
		t5.setText("");
 	 	t6.setText("");
 	 	t7.setText("");
	}
	public void buttonsEnable(boolean b)
	{
 		b1.setEnabled(b);
		b2.setEnabled(b);
		b3.setEnabled(b);
		b4.setEnabled(b);
		b5.setEnabled(b);
		b6.setEnabled(b);
		b7.setEnabled(b);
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
	
	if(e.getActionCommand().equals("new"))
	{
		textsEditable(true);
		b5.setText("Save");
		b5.setMnemonic(KeyEvent.VK_S); 
		ClearTexts(true);
		buttonsEnable(false);
		b5.setEnabled(true);
		jcb=new JComboBox();
		jcb.setFont(new Font("comic sans ms",Font.PLAIN,24));
		remove(t4);
		addC(jcb,4,3,2,1);
		jcb1=new JComboBox();
		jcb1.setFont(new Font("comic sans ms",Font.PLAIN,24));
		remove(t7);
		addC(jcb1,7,3,2,1);
		try{
		Statement st1=DataCon.con.createStatement();
		ResultSet rs1=st1.executeQuery("select max(eid) from emp");
		rs1.next();
		int id=rs1.getInt(1);
		id++;
		t1.setText(Integer.toString(id));
		Statement st2=DataCon.con.createStatement();
		ResultSet rs2=st2.executeQuery("select gen from person");
		while(rs2.next())
			jcb.addItem(rs2.getString(1));
		Statement st3=DataCon.con.createStatement();
		ResultSet rs3=st3.executeQuery("select nation from na");
		while(rs3.next())
			jcb1.addItem(rs3.getString(1));

		}catch(Exception ee){System.out.println();}
		}
		
	
	if(e.getActionCommand().equals("Save"))
	{
		try{
   		PreparedStatement pst1=DataCon.con.prepareStatement("select pid from person where gen=?");
		pst1.setString(1, jcb.getSelectedItem().toString());
		ResultSet rs1=pst1.executeQuery();
//		System.out.println("safe");
		rs1.next();
//System.out.println("safe");
//System.out.println("select pid from person where gen=" + jcb.getSelectedItem().toString() );


		int pid=rs1.getInt("PID");
		PreparedStatement pst2=DataCon.con.prepareStatement("select nid from na where nation=?");
//System.out.println("select nid from na where nation=" + jcb1.getSelectedItem().toString() );
		pst2.setString(1, jcb1.getSelectedItem().toString());
		ResultSet rs2 = pst2.executeQuery();
		rs2.next();
//System.out.println("safe");
	
		int id=rs2.getInt("NID");
//System.out.println(id);	
	
		PreparedStatement pst=DataCon.con.prepareStatement("insert into emp values(?,?,?,?,?,?,?)");
		pst.setInt(1,Integer.parseInt(t1.getText()));
		pst.setString(2,t2.getText());
		SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy");
		pst.setDate(3,new Date(fmt.parse(t3.getText()).getTime()));
		pst.setInt(4,pid);
		pst.setString(5,t5.getText());
		pst.setInt(6,Integer.parseInt(t6.getText()));
		pst.setInt(7,id);					
		pst.executeUpdate();
		DataCon.con.commit();
		}catch(Exception ee){ee.printStackTrace();}
		   	b5.setText("New");
			b5.setMnemonic(KeyEvent.VK_W); 
			buttonsEnable(true);
			textsEditable(false);
			remove(jcb);	
			addC(t4,4,3,2,1);
			remove(jcb1);	
			addC(t7,7,3,2,1);
		}
	if(e.getActionCommand().equals("modify"))
	{
		t2.setEditable(true);
		t3.setEditable(true);
		t5.setEditable(true);
		t6.setEditable(true);
		/*t2.setText("");
		t3.setText("");
		t5.setText("");
		t6.setText("");*/
		b6.setText("update");
		buttonsEnable(false);
		b6.setEnabled(true);
	}
	
	if (e.getActionCommand().equals("update")) 
	{
       b6.setText("Modify");
	       
 try (PreparedStatement pstd = DataCon.con.prepareStatement("update emp set ename=?, edob=?,ea=?,ec=? where eid=?"))
	 {
        pstd.setString(1, t2.getText());
	SimpleDateFormat fmt1 = new SimpleDateFormat("dd/MM/yyyy");

	pstd.setDate(2,new Date(fmt1.parse(t3.getText()).getTime()));
        pstd.setString(3, t5.getText());
	pstd.setInt(4, Integer.parseInt(t6.getText()));
	pstd.setInt(5, Integer.parseInt(t1.getText()));
        pstd.executeUpdate();
        DataCon.con.commit();
        try (PreparedStatement selectStmt = DataCon.con.prepareStatement(
            "SELECT eid, ename, edob, gen, ea, ec, nation  from emp join person on emp.gender=person.pid join na on emp.nid=na.nid")) 	{
            ResultSet rs = selectStmt.executeQuery();
            rs.first(); // Process the result set
            setData();
        }
        
    	  } catch (Exception ee) {}
	}

	 if(e.getSource()==b7)
  	{  
    	if(JOptionPane.showConfirmDialog(null,"Are you sure , Do you want to Delete This Data ??","confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)
    	try{
  	PreparedStatement pstd1=DataCon.con.prepareStatement("delete from emp where eid=?");
  	pstd1.setInt(1,Integer.parseInt(t1.getText().toString()));
  	pstd1.executeUpdate();
System.out.println("safe");
  	DataCon.con.commit();
  	rs=st.executeQuery("SELECT eid, ename, edob, gen, ea, ec, nation  from emp join person on emp.gender=person.pid join na on emp.nid=na.nid");
    	rs.last();
    	setData();

  
   	 }catch(Exception ee){} 
	}
	
	if(e.getSource()==b7)
  	{  
    	if(JOptionPane.showConfirmDialog(null,"Are you sure , Do you want to Delete This Data ??","confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)
    	try{
  	PreparedStatement pstd1=DataCon.con.prepareStatement("delete from emp where eid=?");
  	pstd1.setInt(1,Integer.parseInt(t1.getText().toString()));
  	pstd1.executeUpdate();
System.out.println("safe");
  	DataCon.con.commit();
  	rs=st.executeQuery("SELECT eid, ename, edob, gen, ea, ec, nation  from emp join person on emp.gender=person.pid join na on emp.nid=na.nid");
    	rs.last();
    	setData();
   	 }catch(Exception ee){} 
	}

	if(e.getSource()==b8)
	{
       if(JOptionPane.showConfirmDialog(null,"ARE YOU SURE TO EXIT","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)
	
 	System.exit(0);
	}
	if(e.getSource()==b)
	{
		dispose();
	}
	}

}


















