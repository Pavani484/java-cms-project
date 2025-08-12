import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.ResultSet;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.DriverManager;
import java.io.File;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.text.SimpleDateFormat;
import java.sql.Date;
public class newstu extends JFrame implements ActionListener
{ 
   ResultSet rs;
  JButton b,b1,b2 ;
  JTextField t1,t2,t7,t10,t11,t12,t14,t15,t16,t17,t18,t19,t20,t21,t22,t23,t24,t25,t26,t27,t28,t,t29;
  JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16,l17,l18,l19,l20,l21,l22,l23,l24,l25,l26,l27,l28;
  JComboBox jcb,jcb1,jcb2,jcb3,jcb4,jcb5,jcb6,jcb7;
   Connection con;
  Statement st;
  //GridBagConstraints gc;
   public newstu()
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
	sp.setBackground(Color.ORANGE);
	
   	l1= new JLabel("Student ID");
	l2= new JLabel("Student Name");
	l3= new JLabel("Branch");
	jcb=new JComboBox();
	jcb1=new JComboBox();
	jcb2=new JComboBox();
	jcb3=new JComboBox();
	jcb4=new JComboBox();
	jcb5=new JComboBox();
	jcb6=new JComboBox();
	jcb7=new JComboBox();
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
	l16= new JLabel("Admission Date (dd/mm/yyyy)");
	JPanel gp = new JPanel(new GridLayout(3, 4, 10, 10));
    	gp.setBorder(BorderFactory.createTitledBorder("Parent Guardian Details"));

	gp.setBackground(Color.ORANGE);
	l17= new JLabel("Father Name");
	l18= new JLabel("Father Phone");
	l19= new JLabel("Father Occupation");
	l20= new JLabel("Mother name");
	l21= new JLabel("Mother Phone");
	l22= new JLabel("Mother Occupation");
	
	JPanel sap = new JPanel(new GridLayout(1, 4, 10, 10));
    	sap.setBorder(BorderFactory.createTitledBorder("Student Address Details"));
	sap.setBackground(Color.ORANGE);
	
	
	l23=new JLabel("Current Address");	
	l24=new JLabel("Permanent Address");
	JPanel tp = new JPanel(new GridLayout(7, 2, 10, 10));
    	tp.setBorder(BorderFactory.createTitledBorder("Miscellaneous Details"));
	tp.setBackground(Color.ORANGE);
	l25=new JLabel("Bank Account Number");	
	l26=new JLabel("Bank Name");
	l27=new JLabel("IFSC code");
        l28= new JLabel("Previous School/College Details:");
      
	t1=new JTextField(10);
	t2=new JTextField(10);
	t7=new JTextField(10);
	t10=new JTextField(10);
	t11=new JTextField(10);
	t12=new JTextField(10);
	t14=new JTextField(10);
	t16=new JTextField(10);
	t17=new JTextField(10);
	t18=new JTextField(10);
	t19=new JTextField(10);
	t20=new JTextField(10);
	t21=new JTextField(10);
	t22=new JTextField(10);
	t23=new JTextField(10);
	t24=new JTextField(10);
	t26=new JTextField(10);
	t27=new JTextField(10);
	t25=new JTextField(10);
	t28=new JTextField(10);
	t=new JTextField(10);
	t29=new JTextField(10);

	ImageIcon bi=new ImageIcon("C:\\Users\\PAVANI\\Documents\\emp1.png");
	ImageIcon si=new ImageIcon("C:\\Users\\PAVANI\\Documents\\save1.jpg");
	b=new JButton("Submit",si);
	b1=new JButton("Same");
	b2=new JButton("Back",bi);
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
	 



	t1.setForeground(Color.BLACK); 
	t2.setForeground(Color.BLACK); 
	jcb.setForeground(Color.BLACK); 
	jcb1.setForeground(Color.BLACK); 
	
	jcb2.setForeground(Color.BLACK); 
	jcb3.setForeground(Color.BLACK); 
	t7.setForeground(Color.BLACK); 
	jcb4.setForeground(Color.BLACK); 
	jcb5.setForeground(Color.BLACK); 
	t10.setForeground(Color.BLACK); 
	t11.setForeground(Color.BLACK); 
	t12.setForeground(Color.BLACK); 
	jcb6.setForeground(Color.BLACK); 
	t14.setForeground(Color.BLACK); 
	 
	jcb7.setForeground(Color.BLACK); 
	t16.setForeground(Color.BLACK); 
	t17.setForeground(Color.BLACK); 
	t18.setForeground(Color.BLACK); 
	t19.setForeground(Color.BLACK); 
	t20.setForeground(Color.BLACK); 
	t21.setForeground(Color.BLACK); 
	t22.setForeground(Color.BLACK); 
	t23.setForeground(Color.BLACK); 
	t24.setForeground(Color.BLACK); 
	t26.setForeground(Color.BLACK); 
	t25.setForeground(Color.BLACK);
	t27.setForeground(Color.BLACK); 
	t28.setForeground(Color.BLACK); 
	
 	b.setForeground(Color.BLACK); 
	b1.setForeground(Color.BLACK); 
	 
	 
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
	jcb.setFont(new Font("comic sans ms",Font.PLAIN,24));
	jcb1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	jcb2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	jcb3.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t7.setFont(new Font("comic sans ms",Font.PLAIN,24));
	jcb4.setFont(new Font("comic sans ms",Font.PLAIN,24));
	jcb5.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t10.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t11.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t12.setFont(new Font("comic sans ms",Font.PLAIN,24));
	jcb6.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t14.setFont(new Font("comic sans ms",Font.PLAIN,24));
	jcb7.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t16.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t17.setFont(new Font("comic sans ms",Font.PLAIN,24));	
	t18.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t19.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
 	t20.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t22.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t23.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
 	t24.setFont(new Font("comic sans ms",Font.PLAIN,24));
 	t26.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t27.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t28.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t21.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t25.setFont(new Font("comic sans ms",Font.PLAIN,24));
	 		
	b.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	b2.setFont(new Font("comic sans ms",Font.PLAIN,24)); 

 	b.setMnemonic(KeyEvent.VK_S);
	b2.setMnemonic(KeyEvent.VK_B);
	b1.setMnemonic(KeyEvent.VK_A);
	
	sp.add(l1);
	sp.add(t1);
	sp.add(l2);
	sp.add(t2);
        sp.add(l3);
	sp.add(jcb);
	sp.add(l4);
	sp.add(jcb1);
   	sp.add(l5);
	sp.add(jcb2);
	sp.add(l6);
	sp.add(jcb3);
	sp.add(l7);
	sp.add(t7);
	sp.add(l8);
	sp.add(jcb4);
	sp.add(l9);
	sp.add(jcb5);
	sp.add(l10);
	sp.add(t10);
	sp.add(l11);
	sp.add(t11);
	sp.add(l12);
	sp.add(t12);
	sp.add(l13);
	sp.add(jcb6);
	sp.add(l14);
	sp.add(t14);
	
	
	sp.add(l15);
	sp.add(jcb7);
	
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
	sap.add(b1);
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
	tp.add(b);
	tp.add(b2);
	

	b.addActionListener(this);
	b1.addActionListener(this);
	b2.addActionListener(this);
		

	try{
		Statement st1=DataCon.con.createStatement();
		ResultSet rs1=st1.executeQuery("select max(id) from student2");
		rs1.next();
		int id=rs1.getInt(1);
		id++;
		t1.setText(Integer.toString(id));



		Statement st2=DataCon.con.createStatement();
		ResultSet rs2=st2.executeQuery("select bname from branch");
		while(rs2.next())
			jcb.addItem(rs2.getString(1));
		Statement st3=DataCon.con.createStatement();
		ResultSet rs3=st3.executeQuery("select sname from section");
		while(rs3.next())
			jcb1.addItem(rs3.getString(1));
		Statement st4=DataCon.con.createStatement();
		ResultSet rs4=st4.executeQuery("select y from year");
		while(rs4.next())
			jcb2.addItem(rs4.getString(1));
		Statement st5=DataCon.con.createStatement();
		ResultSet rs5=st5.executeQuery("select gname from gender");
		while(rs5.next())
			jcb3.addItem(rs5.getString(1));
		Statement st6=DataCon.con.createStatement();
		ResultSet rs6=st6.executeQuery("select cname from category");
		while(rs6.next())
			jcb4.addItem(rs6.getString(1));
		Statement st7=DataCon.con.createStatement();
		ResultSet rs7=st7.executeQuery("select rname from religion");
		while(rs7.next())
			jcb5.addItem(rs7.getString(1));
		Statement st8=DataCon.con.createStatement();
		ResultSet rs8=st8.executeQuery("select name from nation");
		while(rs8.next())
			jcb6.addItem(rs8.getString(1));
		Statement st9=DataCon.con.createStatement();
		ResultSet rs9=st9.executeQuery("select bgname from blood");
		while(rs9.next())
			jcb7.addItem(rs9.getString(1));

		}catch(Exception ee){System.out.println(ee);}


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
		new newstu();
	}
	public void actionPerformed(ActionEvent e)
	{
	 	if(e.getSource()==b1)
		{
			t24.setText(t23.getText());

		}
		if(e.getSource()==b)
		{

			try{
   		PreparedStatement pst1=DataCon.con.prepareStatement("select bid from branch where bname=?");
		pst1.setString(1, jcb.getSelectedItem().toString());
		ResultSet rs1=pst1.executeQuery();
		rs1.next();
		int bid=rs1.getInt("bid");
		PreparedStatement pst2=DataCon.con.prepareStatement("select sid from section where sname=?");
		pst2.setString(1, jcb1.getSelectedItem().toString());
		ResultSet rs2 = pst2.executeQuery();
		rs2.next();
		int sid=rs2.getInt("sid");
		PreparedStatement pst3=DataCon.con.prepareStatement("select yid from year where y=?");
		pst3.setString(1, jcb2.getSelectedItem().toString());
		ResultSet rs3 = pst3.executeQuery();
		rs3.next();
		int yid=rs3.getInt("yid");
		PreparedStatement pst4=DataCon.con.prepareStatement("select gid from gender where gname=?");
		pst4.setString(1, jcb3.getSelectedItem().toString());
		ResultSet rs4 = pst4.executeQuery();
		rs4.next();
		int gid=rs4.getInt("gid");
		PreparedStatement pst5=DataCon.con.prepareStatement("select cid from category where cname=?");
		pst5.setString(1, jcb4.getSelectedItem().toString());
		ResultSet rs5 = pst5.executeQuery();
		rs5.next();
		int cid=rs5.getInt("cid");
		PreparedStatement pst6=DataCon.con.prepareStatement("select rid from religion where rname=?");
		pst6.setString(1, jcb5.getSelectedItem().toString());
		ResultSet rs6 = pst6.executeQuery();
		rs6.next();
		int rid=rs6.getInt("rid");
		PreparedStatement pst7=DataCon.con.prepareStatement("select nid from nation where name=?");
		pst7.setString(1, jcb6.getSelectedItem().toString());
		ResultSet rs7 = pst7.executeQuery();
		rs7.next();
		int nid=rs7.getInt("nid");
		PreparedStatement pst8=DataCon.con.prepareStatement("select bgid from blood where bgname=?");
		pst8.setString(1, jcb7.getSelectedItem().toString());
		ResultSet rs8 = pst8.executeQuery();
		rs8.next();
		int bgid=rs8.getInt("bgid");

	
		PreparedStatement pst=DataCon.con.prepareStatement("insert into student2 values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
		pst.setInt(1,Integer.parseInt(t1.getText()));
		pst.setString(2,t2.getText());

		pst.setInt(3,bid);
		pst.setInt(4,sid);
		pst.setInt(5,yid);
		pst.setInt(6,gid);
		SimpleDateFormat fmt = new SimpleDateFormat("dd/MM/yyyy");
		pst.setDate(7,new Date(fmt.parse(t7.getText()).getTime()));
		pst.setInt(8,cid);
		pst.setInt(9,rid);
		pst.setString(10,t10.getText());
		pst.setString(11,t11.getText());
		pst.setInt(12,Integer.parseInt(t12.getText()));
		pst.setInt(13,nid);
		pst.setInt(14,Integer.parseInt(t14.getText()));
		
	
		pst.setInt(15,bgid);

		SimpleDateFormat fmt1 = new SimpleDateFormat("dd/MM/yyyy");
		pst.setDate(16,new Date(fmt1.parse(t16.getText()).getTime()));

		pst.setString(17,t17.getText());
		pst.setInt(18,Integer.parseInt(t18.getText()));
		pst.setString(19,t19.getText());
		
		pst.setString(20,t20.getText());
		pst.setInt(21,Integer.parseInt(t21.getText()));
		pst.setString(22,t22.getText());
		pst.setString(23,t23.getText());
		pst.setString(24,t24.getText());
		pst.setInt(25,Integer.parseInt(t25.getText()));
		pst.setString(26,t26.getText());

		pst.setInt(27,Integer.parseInt(t27.getText()));

		pst.setString(28, t28.getText());    

		pst.executeUpdate();

		DataCon.con.commit();


		}catch(Exception ee)
		{
		JOptionPane.showMessageDialog(null,"Student had been registered ","Information",JOptionPane.INFORMATION_MESSAGE);		
		}


		}
	if(e.getSource()==b2)
	{
		dispose();
	}

	}
}