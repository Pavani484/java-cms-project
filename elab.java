import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class elab extends JFrame implements ActionListener
{
     GridBagConstraints gc;	
     JButton b1,b2,b3,b4,b5,b6;
	ResultSet rs;
	Statement st;
     JLabel l1,l2,l3;
     JTextField t1,t2,t3;		
     public elab()
  {	
	//JLabel image = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\wood11.jpg"));
	//setContentPane(image);
	getContentPane().setBackground(Color.CYAN);
	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
 	setSize(800,600);
	setLocation(d.width/4,d.height/4);
	l1=new JLabel("number of labs");
	l2=new JLabel("number of equipment");
	l3=new JLabel("number of servers");
	b1=new JButton("old Data");
	b2=new JButton(" new Data");

	b3=new JButton("add");
	b4=new JButton("save");
	b5=new JButton("Cancel");
	b6=new JButton("instruments");

	t1=new JTextField(10);
	t2=new JTextField(10);
	t3=new JTextField(10);
	 b1.setForeground(Color.BLACK); 
	b2.setForeground(Color.BLACK); 
	b3.setForeground(Color.BLACK); 
	b4.setForeground(Color.BLACK); 
	b5.setForeground(Color.BLACK); 
	b6.setForeground(Color.BLACK); 
	
	l1.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l2.setFont(new Font("comic sans ms",Font.PLAIN,20));	
	t1.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	t2.setFont(new Font("comic sans ms",Font.PLAIN,20));
	l3.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	t3.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b3.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b4.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b5.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b6.setFont(new Font("comic sans ms",Font.PLAIN,20));




	b1.setFont(new Font("comic sans ms",Font.PLAIN,20));
	b2.setFont(new Font("comic sans ms",Font.PLAIN,20));
	addC(l1,1,1,1,1);
	addC(t1,1,2,1,1);
	addC(l2,2,1,1,1);
	addC(t2,2,2,1,1);
	addC(l3,3,1,1,1);
	addC(t3,3,2,1,1);

	addC(b1,4,1,1,1);
	addC(b2,4,2,1,1);
	addC(b3,5,1,1,1);
	addC(b4,5,2,1,1);
	addC(b5,6,1,1,1);
	addC(b6,6,2,1,1);

	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	b4.addActionListener(this);
	b5.addActionListener(this);
	b6.addActionListener(this);

		try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
	Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
	rs=st.executeQuery(" select nl,nsy,nse from elab");
	}
	catch(Exception e){}
	t1.setEditable(false);
	t2.setEditable(false);
	t3.setEditable(false);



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
 	new elab();
  }
	public void setData()throws Exception
	{						
	t1.setText(Integer.toString(rs.getInt(1)));
	t2.setText(Integer.toString(rs.getInt(2)));
	t3.setText(Integer.toString(rs.getInt(3)));


	
	
	}

  public void actionPerformed(ActionEvent e)
  {
	try{
		if(e.getSource()==b6)
	       {
			new ins();
		}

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
			t1.setEditable(true);
			t2.setEditable(true);
			t3.setEditable(true);
			b1.setEnabled(false);
			t2.setText("");
 	 		t3.setText("");
 	 		t1.setText("");

		
		}
		if(e.getSource()==b4)
	       {
			PreparedStatement pst=DataCon.con.prepareStatement("insert into elab values(?,?,?)");
		pst.setInt(1,Integer.parseInt(t1.getText()));
		pst.setInt(2,Integer.parseInt(t2.getText()));
		pst.setInt(3,Integer.parseInt(t3.getText()));
		pst.executeUpdate();
		DataCon.con.commit();
		t1.setEditable(false);
		t2.setEditable(false);
		t3.setEditable(false);
		b1.setEnabled(true);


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


