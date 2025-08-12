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
public class bookview extends JFrame implements ActionListener
{
     GridBagConstraints gc;	
     JButton b1,b2,b3,b4,b5;
	ResultSet rs;
	Statement st;
     JLabel l1,l2,l3,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l4;
     JTextField t1,t2,t3,t4,t5,t6,t7,t8,t9,t10,t12,t13,t14,t11;		
     public bookview()
  {	
	JLabel image = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\wood11.jpg"));
	setContentPane(image);
	getContentPane().setBackground(Color.PINK);
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
 	setSize(1000,650);
	setLocation(d.width/4,d.height/4);
	l1=new JLabel("ISBN");
	l2=new JLabel("Title");
	l3=new JLabel("Author");
	l4=new JLabel("Edition year(DD/MM/YYYY)");
	l5=new JLabel("Number of copies");
	l6=new JLabel("Pulisher");
	l7=new JLabel("Price");
	l8=new JLabel("Call no.");
	l9=new JLabel("Location");
	l10=new JLabel("Book Category");
	l11=new JLabel("Editor");
	l12=new JLabel("Publication Year(DD/MM/YYYY)");
	l13=new JLabel("Total pages");
	l14=new JLabel("Source of Book");
	b1=new JButton("first");
	b2=new JButton("next");
	b3=new JButton("previous");
	b4=new JButton("last");
	b5=new JButton("Cancel");
	
	t1=new JTextField(10);
	t2=new JTextField(10);
	t3=new JTextField(10);
	t5=new JTextField(10);
	t6=new JTextField(10);
	t7=new JTextField(10);
	t8=new JTextField(10);
	t9=new JTextField(10);
	t10=new JTextField(10);
	t12=new JTextField(10);
	t13=new JTextField(10);
	t4=new JTextField(10);
	t14=new JTextField(10);
	t11=new JTextField(10);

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
	t1.setForeground(Color.BLACK); 
	t2.setForeground(Color.BLACK); 
	t3.setForeground(Color.BLACK); 
	 
	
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
	
	t4.setForeground(Color.BLACK); 
	 b1.setForeground(Color.BLACK); 
	
	b2.setForeground(Color.BLACK); 
	b3.setForeground(Color.BLACK); 
	b4.setForeground(Color.BLACK); 
	b5.setForeground(Color.BLACK); 

	
	l1.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l2.setFont(new Font("comic sans ms",Font.PLAIN,20));
	l3.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	 
	l5.setFont(new Font("comic sans ms",Font.PLAIN,20));
	l6.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l7.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l8.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l9.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l10.setFont(new Font("comic sans ms",Font.PLAIN,20));
	l11.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l12.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l13.setFont(new Font("comic sans ms",Font.PLAIN,20));

	l4.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l14.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	
	t1.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	t2.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t3.setFont(new Font("comic sans ms",Font.PLAIN,20));
	
	t5.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t6.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t7.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t8.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t9.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t10.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	t11.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t12.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t13.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t14.setFont(new Font("comic sans ms",Font.PLAIN,20));
	t4.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	b1.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b2.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b3.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b4.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b5.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	addC(b5,0,2,1,1);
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
	addC(l9,9,1,1,1);
	addC(t9,9,2,1,1);
	addC(l10,10,1,1,1);
	addC(t10,10,2,1,1);
	addC(l11,11,1,1,1);
	addC(t11,11,2,1,1);
	addC(l12,12,1,1,1);
	addC(t12,12,2,1,1);
	addC(l13,13,1,1,1);
	addC(t13,13,2,1,1);
	addC(l14,16,1,1,1);
	addC(t14,16,2,1,1);
	addC(b1,17,1,1,1);
	addC(b2,17,2,1,1);
	addC(b3,18,1,1,1);
	addC(b4,18,2,1,1);
	addC(b5,19,1,2,1);
	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	b4.addActionListener(this);
	b5.addActionListener(this);
	try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery(" select isbn,nt,na,nedy,nnc,np,npr,ncall,nl,cn,ne,npy,ntotal,ns from newbook join bookc on newbook.bcid=bookc.bcid");
	}
	catch(Exception e){}



	setVisible(true);

  }
  public void addC(Component cc,int r,int c,int h,int w)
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
 	new bookview();
  }
	public void setData()throws Exception
	{						
	t1.setText(Integer.toString(rs.getInt(1)));
	t2.setText(rs.getString(2));
	t3.setText(rs.getString(3));
	t4.setText(rs.getString(4));
	t5.setText(Integer.toString(rs.getInt(5)));
	t6.setText(rs.getString(6));
	t7.setText(Integer.toString(rs.getInt(7)));
	t8.setText(Integer.toString(rs.getInt(8)));
	t9.setText(rs.getString(9));
	t10.setText(rs.getString(10));
	t11.setText(rs.getString(11));
	t12.setText(rs.getString(12));
	t13.setText(Integer.toString(rs.getInt(13)));
	t14.setText(rs.getString(14));
	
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
			rs.last();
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
			JOptionPane.showMessageDialog(null," No More Data not Found","Information",JOptionPane.INFORMATION_MESSAGE);	
			}	
  }
}


