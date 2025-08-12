
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.text.SimpleDateFormat;
import java.sql.Date;
public class promote extends JFrame implements ActionListener
{ 
   ResultSet rs;
  
  JButton b1,b2,b3,b4,b5,b6,b7,b8,b;
  JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9,t10,t11,t12,t13,t14,t15,t16,t17,t18,t19,t20,t21,t22,t23,t24,t25,t26,t27,t28;
  JLabel  l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16,l17,l18,l19,l20,l21,l22,l23,l24,l25,l26,l27,l28;

   Connection con;
  Statement st;
   JPanel sp;
   public promote()
  {	
	JPanel p = new JPanel();
	Dimension g= Toolkit.getDefaultToolkit().getScreenSize();
	setSize(g.width,g.height);
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);	
	        setLayout(new BorderLayout());
	
  
	p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));

        sp=new JPanel(new GridLayout(9,4,10,10));
	sp.setBorder(BorderFactory.createTitledBorder("Student  Details"));
	sp.setBackground(Color.PINK); 	
	//l=new JLabel("Student Registration  Form");
   	l1= new JLabel("Student ID");
	l2= new JLabel("Student Name");
	l3= new JLabel("Branch");
	l4= new JLabel("Section");
	l5= new JLabel("year of studing");
	l6= new JLabel("Gender");
	l7= new JLabel("Date of Birth(dd/mm/yyyy)");
	l8= new JLabel("Student Category");
	l9= new JLabel("Religion");
	l10= new JLabel("Caste");
	l11= new JLabel("Email");
	l12= new JLabel("Contact number");
	l13= new JLabel("Nationality");
	l14= new JLabel("Admission Number");
	l15= new JLabel("Blood Group");
	l16= new JLabel("Admission Date(dd/mm/yyyy) ");
	JPanel gp = new JPanel(new GridLayout(3, 4, 10, 10));
    	gp.setBorder(BorderFactory.createTitledBorder("Parent Guardian Details"));
	gp.setBackground(Color.PINK); 
	l17= new JLabel("Father Name");
	l18= new JLabel("Father Phone");
	l19= new JLabel("Father Occupation");
	l20= new JLabel("Mother name");
	l21= new JLabel("Mother Phone");
	l22= new JLabel("Mother Occupation");
	JPanel sap = new JPanel(new GridLayout(1, 4, 10, 10));
    	sap.setBorder(BorderFactory.createTitledBorder("Student Address Details"));
	sap.setBackground(Color.PINK); 
	l23=new JLabel("Current Address");	
	l24=new JLabel("Permanent Address");
	
	JPanel tp = new JPanel(new GridLayout(10, 2, 10, 10));
    	tp.setBorder(BorderFactory.createTitledBorder("Miscellaneous Details"));
	tp.setBackground(Color.PINK); 
	l25=new JLabel("Bank Account Number");	
	l26=new JLabel("Bank Name");
	l27=new JLabel("IFSC code");
        l28= new JLabel("Previous College Details:");    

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
	t11=new JTextField(10);
	t12=new JTextField(10);
	t13=new JTextField(10);
	t14=new JTextField(10);
	t15=new JTextField(10);
	t16=new JTextField(10);
	t17=new JTextField(10);
	t18=new JTextField(10);
	t19=new JTextField(10);
	t20=new JTextField(10);
	t21=new JTextField(10);
	t22=new JTextField(10);
	t23=new JTextField(10);
	t24=new JTextField(10);
	t25=new JTextField(10);
	t26=new JTextField(10);
	t27=new JTextField(10);
	t28=new JTextField(10);
	ImageIcon fi=new ImageIcon("C:\\Users\\PAVANI\\Pictures\\a.png");
	ImageIcon ni=new ImageIcon("C:\\Users\\PAVANI\\Documents\\ne.png");
	ImageIcon ei=new ImageIcon("C:\\Users\\PAVANI\\Pictures\\619539_close_delete_dismiss_exit_cancel_icon.png");
	ImageIcon pi=new ImageIcon("C:\\Users\\PAVANI\\Documents\\emp1.png");
	ImageIcon li=new ImageIcon("C:\\Users\\PAVANI\\Documents\\lll.png");
	ImageIcon nei=new ImageIcon("C:\\Users\\PAVANI\\Documents\\nen1.jpg");
	ImageIcon mi=new ImageIcon("C:\\Users\\PAVANI\\Documents\\mod1.jpg");
	ImageIcon di=new ImageIcon("C:\\Users\\PAVANI\\Documents\\delete1.png");
	ImageIcon bi=new ImageIcon("C:\\Users\\PAVANI\\Documents\\emp1.png");
	b=new JButton("Back");
	b1=new JButton("first",fi);
	b2=new JButton("next",ni);
	b3=new JButton("previous",pi);
	b4=new JButton("last",li);
	b5=new JButton("new",nei);
	b6=new JButton("modify",mi);
	b7=new JButton("delete",di);
	b8=new JButton("exit",ei);
	b=new JButton("Back",bi);
	
	//l.setForeground(Color.BLACK);
	l1.setForeground(Color.BLACK);
	l2.setForeground(Color.BLACK);
	l3.setForeground(Color.BLACK);
	l4.setForeground(Color.BLACK);
	l5.setForeground(Color.BLACK);
	l6.setForeground(Color.BLACK);
	l7.setForeground(Color.BLACK);
	l8.setForeground(Color.BLACK);
	l9.setForeground(Color.BLACK);
	l10.setForeground(Color.BLACK);
	l11.setForeground(Color.BLACK);
	l12.setForeground(Color.BLACK);
	l13.setForeground(Color.BLACK);
	l14.setForeground(Color.BLACK); 
	l15.setForeground(Color.BLACK);
	l16.setForeground(Color.BLACK);
	l17.setForeground(Color.BLACK);
	l18.setForeground(Color.BLACK);
	l19.setForeground(Color.BLACK);
	l20.setForeground(Color.BLACK);
	l21.setForeground(Color.BLACK);
	l22.setForeground(Color.BLACK);
	l23.setForeground(Color.BLACK);
	l24.setForeground(Color.BLACK);
	l25.setForeground(Color.BLACK);
	l26.setForeground(Color.BLACK);
	l27.setForeground(Color.BLACK);
	l28.setForeground(Color.BLACK);
	


	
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
	t11.setForeground(Color.BLUE);
	t12.setForeground(Color.BLUE);
	t13.setForeground(Color.BLUE);
	t14.setForeground(Color.BLUE);
	 t15.setForeground(Color.BLUE);
	t16.setForeground(Color.BLUE);
	t17.setForeground(Color.BLUE);
	t18.setForeground(Color.BLUE);
	t19.setForeground(Color.BLUE);
	t20.setForeground(Color.BLUE);
	t21.setForeground(Color.BLUE);
	t22.setForeground(Color.BLUE);
	t23.setForeground(Color.BLUE);
	t24.setForeground(Color.BLUE);
	t25.setForeground(Color.BLUE);
	t26.setForeground(Color.BLUE);
	t27.setForeground(Color.BLUE);
	t28.setForeground(Color.BLUE);

	
	//l.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l3.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l5.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l6.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l8.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l9.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l10.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l11.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l12.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l13.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l14.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l15.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l16.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l17.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l18.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l19.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l20.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l21.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l22.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l23.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l24.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l25.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l26.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l27.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l28.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	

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
	t11.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t12.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t13.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t14.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t15.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t16.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t17.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t18.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t19.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
 	t20.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t21.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t22.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t23.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
 	t24.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t25.setFont(new Font("comic sans ms",Font.PLAIN,24));
  	t26.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t27.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t28.setFont(new Font("comic sans ms",Font.PLAIN,24));
	 		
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
	//sp.add(l);
	sp.add(l1);
	sp.add(t1);
	sp.add(l2);
	sp.add(t2);
        sp.add(l3);
	sp.add(t3);
	sp.add(l4);
	sp.add(t4);
	
   	sp.add(l5);
	sp.add(t5);
	sp.add(l6);
	sp.add(t6);
	sp.add(l7);
	sp.add(t7);
	sp.add(l8);
	sp.add(t8);
	sp.add(l9);
	sp.add(t9);
	sp.add(l10);
	sp.add(t10);
	sp.add(l11);
	sp.add(t11);
	sp.add(l12);
	sp.add(t12);
	sp.add(l13);
	sp.add(t13);
	sp.add(l14);
	sp.add(t14);
	
	
	sp.add(l15);
	sp.add(t15);
	sp.add(l16);
	sp.add(t16);

	gp.add(l17);
	gp.add(t17);
	gp.add(l18);
	gp.add(t18);
	gp.add(l19);
	gp.add(t19);
	gp.add(l20);
	gp.add(t20);
	gp.add(l21);
	gp.add(t21);
	gp.add(l22);
	gp.add(t22);
	sap.add(l23);
	sap.add(t23);
	sap.add(l24);
	sap.add(t24);
	tp.add(l25);
	tp.add(t25);
	tp.add(l26);
	tp.add(t26);
	tp.add(l27);
	tp.add(t27);
	tp.add(l28);
	tp.add(t28);
	tp.add(b1);
	tp.add(b2);
	tp.add(b3);
	tp.add(b4);
	tp.add(b5);
	tp.add(b6);
	tp.add(b7);
	tp.add(b);	
	tp.add(b8);

	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	b4.addActionListener(this);
	b5.addActionListener(this);
	b6.addActionListener(this);
	b7.addActionListener(this);
	b8.addActionListener(this);
	b.addActionListener(this);
	//t1.setEditable(false);
		t1.setEditable(true);
	textsEditable(false);

	try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery("select id, ssname, bname,sname,y,gname,dob,cname,rname,scaste,semail,scon,name,ad,bgname,a,fn,fc,fo,mn,mc,mo,ca,pa,ban,bn,ifsc,psd from student2 join branch on student2.bid=branch.bid join section on student2.sid=section.sid join year on student2.yid=year.yid join gender on student2.gid=gender.gid join category on student2.cid=category.cid join religion on student2.rid=religion.rid join nation on student2.nid=nation.nid join blood on student2.bgid=blood.bgid");
	}
	catch(Exception e){}

	add(p, BorderLayout.CENTER);
	p.add(sp);
	p.add(gp);
	p.add(sap);
	p.add(tp);
	JScrollPane sp1 = new JScrollPane(p);
        add(sp1);

	setVisible(true);
  }
  
	public static void main(String a[])
	{
		new promote();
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
		t11.setEditable(b);
 	 	t12.setEditable(b);
 	 	t13.setEditable(b);
		t14.setEditable(b);
	 	t15.setEditable(b);
 	 	t16.setEditable(b);
		t17.setEditable(b);
 	 	t18.setEditable(b);
 	 	t19.setEditable(b);
		t20.setEditable(b);
		t21.setEditable(b);
 	 	t22.setEditable(b);
		t23.setEditable(b);
 	 	t24.setEditable(b);
 	 	t25.setEditable(b);
		t26.setEditable(b);
 	 	t27.setEditable(b);
		t28.setEditable(b);
 	 	

 	 			
	}
  	public void setData()throws Exception
	{						
	t1.setText(Integer.toString(rs.getInt(1)));
	t2.setText(rs.getString(2));
	t3.setText(rs.getString(3));
	t4.setText(rs.getString(4));
	t5.setText(Integer.toString(rs.getInt(5)));
	t6.setText(rs.getString(6));
	t7.setText(rs.getString(7));
	t8.setText(rs.getString(8));
	t9.setText(rs.getString(9));
	t10.setText(rs.getString(10));
	t11.setText(rs.getString(11));
	t12.setText(Integer.toString(rs.getInt(12)));
	t13.setText(rs.getString(13));
	t14.setText(Integer.toString(rs.getInt(14)));
	t15.setText(rs.getString(15));
	t16.setText(rs.getString(16));
	t17.setText(rs.getString(17));
	t18.setText(Integer.toString(rs.getInt(18)));
	t19.setText(rs.getString(19));
	t20.setText(rs.getString(20));
	t21.setText(Integer.toString(rs.getInt(21)));
	t22.setText(rs.getString(22));
	t23.setText(rs.getString(23));
	t24.setText(rs.getString(24));
	t25.setText(Integer.toString(rs.getInt(25)));
	t26.setText(rs.getString(26));
	t27.setText(Integer.toString(rs.getInt(27)));
	t28.setText(rs.getString(28));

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
		t11.setText("");
 	 	t12.setText("");
 	 	t13.setText("");
		t14.setText("");
 	 	t15.setText("");
 	 	t16.setText("");
		t17.setText("");
 	 	t18.setText("");
 	 	t19.setText("");
		t20.setText("");
 	 	t22.setText("");
		t21.setText("");
		t23.setText("");
 	 	t24.setText("");
 	 	t25.setText("");
		t26.setText("");
 	 	t27.setText("");
 	 	t28.setText("");
				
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
		if(e.getSource()==b5)
		{
			/*try{
		Statement st1=DataCon.con.createStatement();
		ResultSet rs1=st1.executeQuery("select max(yid) from student21");
		rs1.next();
		int yid=rs1.getInt(5);
		yid++;
		t5.setText(Integer.toString(yid));
			}catch(Exception ee){System.out.println(ee);}*/
	
			try{
				Statement st1=DataCon.con.createStatement();
				int stuid=Integer.parseInt(t1.getText());
				ResultSet rs1=st1.executeQuery("select * from student21 where id='"+stuid+"' ");
				if(rs.next())
				{
					t1.setText(Integer.toString(rs.getInt(1)));
	t2.setText(rs.getString(2));
	t3.setText(rs.getString(3));
	t4.setText(rs.getString(4));
	t5.setText(Integer.toString(rs.getInt(5)));
	t6.setText(rs.getString(6));
	t7.setText(rs.getString(7));
	t8.setText(rs.getString(8));
	t9.setText(rs.getString(9));
	t10.setText(rs.getString(10));
	t11.setText(rs.getString(11));
	t12.setText(Integer.toString(rs.getInt(12)));
	t13.setText(rs.getString(13));
	t14.setText(Integer.toString(rs.getInt(14)));
	t15.setText(rs.getString(15));
	t16.setText(rs.getString(16));
	t17.setText(rs.getString(17));
	t18.setText(Integer.toString(rs.getInt(18)));
	t19.setText(rs.getString(19));
	t20.setText(rs.getString(20));
	t21.setText(Integer.toString(rs.getInt(21)));
	t22.setText(rs.getString(22));
	t23.setText(rs.getString(23));
	t24.setText(rs.getString(24));
	t25.setText(Integer.toString(rs.getInt(25)));
	t26.setText(rs.getString(26));
	t27.setText(Integer.toString(rs.getInt(27)));
	t28.setText(rs.getString(28));
		
				}
				}catch(Exception ee){}					
			}
		if(e.getActionCommand().equals("modify"))
	{
		t2.setEditable(true);
		t7.setEditable(true);
		t10.setEditable(true);
		t11.setEditable(true);
		t12.setEditable(true);
		t14.setEditable(true);
		t16.setEditable(true);
		t17.setEditable(true);
		t18.setEditable(true);
		t19.setEditable(true);
		t20.setEditable(true);
		t21.setEditable(true);		
		t22.setEditable(true);
		t23.setEditable(true);
		t24.setEditable(true);
		t26.setEditable(true);
		t25.setEditable(true);
		t27.setEditable(true);
		t28.setEditable(true);
		t2.setText("");
		t7.setText("");
		t10.setText("");
		t11.setText("");
		t12.setText("");
		t14.setText("");
		t16.setText("");
		t17.setText("");
		t18.setText("");
		t19.setText("");
		t20.setText("");
		t21.setText("");
		t22.setText("");
		t23.setText("");
		t24.setText("");
		t25.setText("");
		t26.setText("");
		t27.setText("");
		t28.setText("");

				
		b6.setText("update");
		buttonsEnable(false);
		b6.setEnabled(true);
	}
	
	if (e.getActionCommand().equals("update")) 
	{
       	b6.setText("Modify");
 try (PreparedStatement pstd = DataCon.con.prepareStatement("update student21 set ssname=?,dob=?,semail=?,scon=?,ad=?,a=?,fn=?,fc=?,fo=?,mn=?,mc=?,mo=?,ca=?,pa=?,ban=?,bn=?,ifsc=?,psd=? where id=?"))
	 {
        pstd.setString(1, t2.getText());
System.out.println("safe");
	SimpleDateFormat fmt1 = new SimpleDateFormat("dd/MM/yyyy");
	pstd.setDate(2,new Date(fmt1.parse(t7.getText()).getTime()));
        pstd.setString(3, t11.getText());
	pstd.setInt(4, Integer.parseInt(t12.getText()));
	
	pstd.setInt(5, Integer.parseInt(t14.getText()));
System.out.println("safe");
	
	SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy");
	pstd.setDate(6,new Date(fmt.parse(t16.getText()).getTime()));
        
System.out.println("safe");

	pstd.setString(7, t17.getText());
	pstd.setInt(8, Integer.parseInt(t18.getText()));
	pstd.setString(9, t19.getText());
	
	pstd.setString(10, t20.getText());
	pstd.setInt(11, Integer.parseInt(t21.getText()));
	pstd.setString(12, t22.getText());
System.out.println("safe");
	
	pstd.setString(13, t23.getText());
	pstd.setString(14, t24.getText());
	pstd.setInt(15, Integer.parseInt(t25.getText()));
	pstd.setString(16, t26.getText());
	pstd.setInt(17, Integer.parseInt(t27.getText()));
	pstd.setString(18, t28.getText());
	pstd.setInt(19, Integer.parseInt(t1.getText()));
System.out.println("safe");

        pstd.executeUpdate();
System.out.println("safe");

        DataCon.con.commit();
System.out.println("safe");
        try (PreparedStatement selectStmt = DataCon.con.prepareStatement("select id, ssname, bname,sname,y,gname,dob,cname,rname,scaste,semail,scon,name,ad,bgname,a,fn,fc,fo,mn,mc,mo,ca,pa,ban,bn,ifsc,psd from student21 join branch on student21.bid=branch.bid join section on student21.sid=section.sid join year on student21.yid=year.yid join gender on student21.gid=gender.gid join category on student21.cid=category.cid join religion on student21.rid=religion.rid join nation on student21.nid=nation.nid join blood on student21.bgid=blood.bgid")) 	{
            ResultSet rs = selectStmt.executeQuery();
            rs.last();
System.out.println("safe");
            setData();
        }
        
    	  } catch (Exception ee) { System.out.println(ee);}
	}
	if(e.getSource()==b7)
  	{  
    	if(JOptionPane.showConfirmDialog(null,"Are you sure , Do you want to Delete This Data ??","confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)
    	try{
  	PreparedStatement pstd1=DataCon.con.prepareStatement("delete from student21 where id=?");
  	pstd1.setInt(1,Integer.parseInt(t1.getText().toString()));
  	pstd1.executeUpdate();
  	DataCon.con.commit();
  	rs=st.executeQuery("select id, ssname, bname,sname,y,gname,dob,cname,rname,scaste,semail,scon,name,ad,bgname,a,fn,fc,fo,mn,mc,mo,ca,pa,ban,bn,ifsc,psd from student21 join branch on student21.bid=branch.bid join section on student21.sid=section.sid join year on student21.yid=year.yid join gender on student21.gid=gender.gid join category on student21.cid=category.cid join religion on student21.rid=religion.rid join nation on student21.nid=nation.nid join blood on student21.bgid=blood.bgid");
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
