import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class stu extends JFrame implements ActionListener
{ 
   ResultSet rs;
  JButton b1,b2,b3,b4,b5,b6,b7,b8;
  JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9,t10,t11,t12,t13,t14,t15,t16,t17,t18,t19,t20,t21,t22,t23,t24,t25,t26,t27,t28,t29,t30,t31;
  JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16,l17,l18,l19,l20,l21,l22,l23,l24,l25,l26,l27,l28,l29,l30,l31;
  //JComboBox jcb;
   Connection con;
  Statement st;
  //GridBagConstraints gc;
   public stu()
  {
	Dimension g= Toolkit.getDefaultToolkit().getScreenSize();
	setSize(g.width,g.height);
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);	
	setTitle("Student Addmission");
        setLayout(new BorderLayout());
  	JPanel p = new JPanel();
	p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JPanel sp=new JPanel(new GridLayout(9,4,10,10));
	sp.setBorder(BorderFactory.createTitledBorder("Student  Details")); 	

   	l1= new JLabel("Student ID");
	l2= new JLabel("Student Name");
	l3= new JLabel("Branch");
	l4= new JLabel("Section");
	l5= new JLabel("year of studing");
	l6= new JLabel("Gender");
	l7= new JLabel("Date of Birth");
	l8= new JLabel("Student Category");
	l9= new JLabel("Religion");
	l10= new JLabel("Caste");
	l11= new JLabel("Email");
	l12= new JLabel("Contact number");
	l13= new JLabel("Nationality");
	l14= new JLabel("Admission Number");
	l15= new JLabel("Student Photo");
	l16= new JLabel("Blood Group");
	l17= new JLabel("Admission Date ");
	JPanel gp = new JPanel(new GridLayout(4, 4, 10, 10));
    	gp.setBorder(BorderFactory.createTitledBorder("Parent Guardian Details"));

	l18= new JLabel("Father Name");
	l19= new JLabel("Father Phone");
	l20= new JLabel("Father Occupation");
	l21= new JLabel("Father Photo");
	l22= new JLabel("Mother name");
	l23= new JLabel("Mother Phone");
	l24= new JLabel("Mother Occupation");
	l25= new JLabel("Mother Photo ");
	JPanel sap = new JPanel(new GridLayout(1, 4, 10, 10));
    	sap.setBorder(BorderFactory.createTitledBorder("Student Address Details"));
	l26=new JLabel("Current Address");	
	l27=new JLabel("Permanent Address");
	JPanel tp = new JPanel(new GridLayout(5, 4, 10, 10));
    	tp.setBorder(BorderFactory.createTitledBorder("Miscellaneous Details"));
	l28=new JLabel("Bank Account Number");	
	l29=new JLabel("Bank Name");
	l30=new JLabel("IFSC code");
        l31= new JLabel("Previous School Details:");
      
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
	t29=new JTextField(10);
	t30=new JTextField(10);
	t31=new JTextField(10);


	ImageIcon ei=new ImageIcon("C:\\Users\\PAVANI\\Pictures\\619539_close_delete_dismiss_exit_cancel_icon.png");

	b1=new JButton("first");
	b2=new JButton("next");
	b3=new JButton("previous");
	b4=new JButton("last");
	b5=new JButton("new");
	b6=new JButton("modify");
	b7=new JButton("delete");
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
	l29.setForeground(Color.BLACK); 
	l30.setForeground(Color.BLACK); 
	l31.setForeground(Color.BLACK);  



	t1.setForeground(Color.BLACK); 
	t2.setForeground(Color.BLACK); 
	t3.setForeground(Color.BLACK); 
	t4.setForeground(Color.BLACK); 
	
	t5.setForeground(Color.BLACK); 
	t6.setForeground(Color.BLACK); 
	t7.setForeground(Color.BLACK); 
	t8.setForeground(Color.BLACK); 
	t9.setForeground(Color.BLACK); 
	t10.setForeground(Color.BLACK); 
	t11.setForeground(Color.BLACK); 
	t12.setForeground(Color.BLACK); 
	t13.setForeground(Color.BLACK); 
	t14.setForeground(Color.BLACK); 
	 
	t15.setForeground(Color.BLACK); 
	t16.setForeground(Color.BLACK); 
	t17.setForeground(Color.BLACK); 
	t18.setForeground(Color.BLACK); 
	t19.setForeground(Color.BLACK); 
	t20.setForeground(Color.BLACK); 
	t21.setForeground(Color.BLACK); 
	t22.setForeground(Color.BLACK); 
	t23.setForeground(Color.BLACK); 
	t24.setForeground(Color.BLACK); 
	t25.setForeground(Color.BLACK); 
	t26.setForeground(Color.BLACK); 
	t27.setForeground(Color.BLACK); 
	t28.setForeground(Color.BLACK); 
	t29.setForeground(Color.BLACK); 
	t30.setForeground(Color.BLACK);
	t31.setForeground(Color.BLACK);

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
	l29.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l30.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l31.setFont(new Font("comic sans ms",Font.PLAIN,24));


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
	t29.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t30.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t31.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
 		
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

	sp.add(l17);
	sp.add(t17);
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
	gp.add(l23);
	gp.add(t23);
	gp.add(l24);
	gp.add(t24);
	gp.add(l25);
	gp.add(t25);
	sap.add(l26);
	sap.add(t26);
	sap.add(l27);
	sap.add(t27);
	tp.add(l28);
	tp.add(t28);
	tp.add(l29);
	tp.add(t29);
	tp.add(l30);
	tp.add(t30);
	tp.add(l31);
	tp.add(t31);
		
	tp.add(b1);
	tp.add(b2);
	tp.add(b3);
	tp.add(b4);
	tp.add(b5);
	tp.add(b6);
	tp.add(b7);
	tp.add(b8);

	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	b4.addActionListener(this);
	b5.addActionListener(this);
	b6.addActionListener(this);
	b7.addActionListener(this);
	b8.addActionListener(this);

	t1.setEditable(false);
	textsEditable(false);

	try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery("select id, ssname, bname,sname,y,gname,dob,cname,rname,scaste,semail,scon,name,ad,sp,bgname,a  from student join branch on student.bid=branch.bid join section on student.sid=section.sid join year on student.yid=year.yid join gender on student.gid=gender.gid join category on student.cid=category.cid join religion on student.rid=religion.rid join nation on student.nid=nation.nid join blood on student.bgid=blood.bgid");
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
		new stu();
	}
}