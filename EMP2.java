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

public class EMP2 extends JFrame implements ActionListener
{ 
   ResultSet rs;
  JButton b1,b2,b3,b4,b5,b6,b7,b8,b;
  JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9,t10;
  JLabel l1,l2,l3,l4,l6,l7,l5,l8,l9,l11;
  JComboBox jcb,jcb1;
  Connection con;
  Statement st;
  GridBagConstraints gc;
   public EMP2()
  {
	try{	
	 Image img = ImageIO.read(new File("C:\\Users\\PAVANI\\Documents\\employee1.png"));
	ImageIcon icon = new ImageIcon(img.getScaledInstance(1520,1084, Image.SCALE_SMOOTH));
                JLabel background = new JLabel(icon);
	setContentPane(background);
                setLayout(new BorderLayout());

	 setExtendedState(JFrame.MAXIMIZED_BOTH);  
                setUndecorated(true);  
                
	}catch(Exception e){}



	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
	Dimension g= Toolkit.getDefaultToolkit().getScreenSize();
	setSize(g.width,g.height);
	//setLocation(g.width/4,g.height/4);
	
   	l1=new JLabel("Emp Id");
	l2=new JLabel("Emp Name");
	l3=new JLabel("Email Id");
	l4=new JLabel("Department");
	l5=new JLabel("Hire Date(DD/MM/YYYY)");
	l6=new JLabel("Salary");
	l7=new JLabel("Qualification");
	l8=new JLabel("Status");
	l9=new JLabel("Employee type");
	l11=new JLabel("Experience");
	t1=new JTextField(10);
	t2=new JTextField(10);
	t3=new JTextField(10);
	t4=new JTextField(10);
	t5=new JTextField(10);
	t6=new JTextField(10);
	t7=new JTextField(10);
	t8=new JTextField(10);
	t9=new JTextField(10);
	t10=new JTextField(10);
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
	l8.setForeground(Color.BLACK); 
	l9.setForeground(Color.BLACK); 
	l11.setForeground(Color.BLACK); 

	t1.setForeground(Color.BLUE); 
	t2.setForeground(Color.BLUE);
	t3.setForeground(Color.BLUE);
	t4.setForeground(Color.BLUE); 
	t5.setForeground(Color.BLUE);
	t6.setForeground(Color.BLUE);
	t7.setForeground(Color.BLUE); 
	t8.setForeground(Color.BLUE); 
	t9.setForeground(Color.BLUE); 
	t10.setForeground(Color.BLUE); 

	b.setForeground(Color.BLACK); 
 	b1.setForeground(Color.BLACK); 
	b2.setForeground(Color.BLACK); 
	b3.setForeground(Color.BLACK); 
	b4.setForeground(Color.BLACK);
 	b5.setForeground(Color.BLACK); 
	b6.setForeground(Color.BLACK); 
	b7.setForeground(Color.BLACK); 
	b8.setForeground(Color.BLACK);

	 
 	l1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l3.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l5.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l6.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l8.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l9.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l11.setFont(new Font("comic sans ms",Font.PLAIN,24)); 

	t1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t3.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t5.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t6.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t8.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t9.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t10.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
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
	addC(l11,10,1,2,1);
	addC(t10,10,3,2,1);
	addC(b,0,4,1,1);
	addC(b1,11,1,1,1);
	addC(b2,11,2,1,1);
	addC(b3,11,3,1,1);
	addC(b4,11,4,1,1);
	addC(b5,12,1,1,1);
	addC(b6,12,2,1,1);
	addC(b7,12,3,1,1);
	addC(b8,12,4,1,1);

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

	try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery("SELECT id, name, email,dname,hire,sal,qual,status,kind,experience  from emp1 join dep on emp1.did=dep.did join type on emp1.tid=type.tid");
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
		new EMP2();
	}

	public void textsEditable(boolean b)
	{
		t2.setEditable(b);
		t3.setEditable(b);
		t4.setEditable(b);
		t5.setEditable(b);
		t6.setEditable(b);
		t7.setEditable(b);
		t8.setEditable(b);
		t9.setEditable(b);
		t10.setEditable(b);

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
	t8.setText(rs.getString(8));	
	t9.setText(rs.getString(9));
	t10.setText(rs.getString(10));
	}
	public void ClearTexts(boolean b)
	{
 	 	t2.setText("");
 	 	t3.setText("");
 	 	t4.setText("");
		t5.setText("");
 	 	t6.setText("");
 	 	t7.setText("");
		t8.setText("");
 	 	t9.setText("");
 	 	t10.setText("");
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
	catch(Exception ee)	{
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
		remove(t9);
		addC(jcb1,9,3,2,1);
		try{
		Statement st1=DataCon.con.createStatement();
		ResultSet rs1=st1.executeQuery("select max(id) from emp1");
		rs1.next();
		int id=rs1.getInt(1);
		id++;
		t1.setText(Integer.toString(id));
		Statement st2=DataCon.con.createStatement();
		ResultSet rs2=st2.executeQuery("select dname from dep");
		while(rs2.next())
			jcb.addItem(rs2.getString(1));
		Statement st3=DataCon.con.createStatement();
		ResultSet rs3=st3.executeQuery("select kind from type");
		while(rs3.next())
			jcb1.addItem(rs3.getString(1));

		}catch(Exception ee){System.out.println(ee);}
	}

		if(e.getActionCommand().equals("Save"))
	{
		try{
   		PreparedStatement pst1=DataCon.con.prepareStatement("select did from dep where dname=?");
		pst1.setString(1, jcb.getSelectedItem().toString());
		ResultSet rs1=pst1.executeQuery();
		
		rs1.next();

		int did=rs1.getInt("did");
		PreparedStatement pst2=DataCon.con.prepareStatement("select tid from type where kind=?");
		pst2.setString(1, jcb1.getSelectedItem().toString());
		ResultSet rs2 = pst2.executeQuery();
		rs2.next();

	
		int tid=rs2.getInt("tid");
	
	
		PreparedStatement pst=DataCon.con.prepareStatement("insert into emp1 values(?,?,?,?,?,?,?,?,?,?)");
		pst.setInt(1,Integer.parseInt(t1.getText()));
		pst.setString(2,t2.getText());
		pst.setString(3,t3.getText());
		pst.setInt(4,did);
		SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy");
		pst.setDate(5,new Date(fmt.parse(t5.getText()).getTime()));
		
		
		pst.setInt(6,Integer.parseInt(t6.getText()));
		pst.setString(7,t7.getText());
		pst.setString(8,t8.getText());
		pst.setInt(9,tid);
		pst.setInt(10,Integer.parseInt(t10.getText()));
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
			addC(t9,9,3,2,1);
	}
	if(e.getActionCommand().equals("modify"))
	{
		t2.setEditable(true);
		t3.setEditable(true);
		t5.setEditable(true);
		t6.setEditable(true);
		t7.setEditable(true);
		t8.setEditable(true);
		t10.setEditable(true);

		/*t2.setText("");
		t3.setText("");
		t5.setText("");
		t6.setText("");
		t7.setText("");
		t8.setText("");
		t10.setText("");*/
		
		b6.setText("update");
		buttonsEnable(false);
		b6.setEnabled(true);
	}
	
	if (e.getActionCommand().equals("update")) 
	{
       b6.setText("Modify");
	      
 try (PreparedStatement pstd = DataCon.con.prepareStatement("update emp1 set name=?, email=?,hire=?,sal=?,qual=?,status=?,experience=? where id=?"))
	 {
        pstd.setString(1, t2.getText());
	pstd.setString(2, t3.getText());
	SimpleDateFormat fmt1 = new SimpleDateFormat("dd/MM/yyyy");

	pstd.setDate(3,new Date(fmt1.parse(t5.getText()).getTime()));
        
	pstd.setInt(4, Integer.parseInt(t6.getText()));
	pstd.setString(5, t7.getText());
	pstd.setString(6, t8.getText());
	pstd.setInt(7, Integer.parseInt(t10.getText()));
	pstd.setInt(8, Integer.parseInt(t1.getText()));

        pstd.executeUpdate();
        DataCon.con.commit();
        try (PreparedStatement selectStmt = DataCon.con.prepareStatement(
            " SELECT id, name, email,dname,hire,sal,qual,status,kind,experience  from emp1 join dep on emp1.did=dep.did join type on emp1.tid=type.tid")) 	{
            ResultSet rs = selectStmt.executeQuery();
            rs.last(); // Process the result set
            setData();
        }
        
    	  } catch (Exception ee) {}
	}
		
	if(e.getSource()==b7)
  	{  
    	if(JOptionPane.showConfirmDialog(null,"Are you sure , Do you want to Delete This Data ??","confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)
    	try{
  	PreparedStatement pstd1=DataCon.con.prepareStatement("delete from emp1 where id=?");
  	pstd1.setInt(1,Integer.parseInt(t1.getText().toString()));
  	pstd1.executeUpdate();
  	DataCon.con.commit();
  	rs=st.executeQuery("SELECT id, name, email,dname,hire,sal,qual,status,kind,experience  from emp1 join dep on emp1.did=dep.did join type on emp1.tid=type.tid");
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