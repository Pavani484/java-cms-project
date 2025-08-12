import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;
public class Emp extends JFrame implements ActionListener
{ 
   ResultSet rs;
  JButton b1,b2,b3,b4,b5,b6,b7,b8;
  JTextField t1,t2,t3,t4;
  JLabel l1,l2,l3,l4;
  JComboBox jcb;
  Connection con;
  Statement st;
  GridBagConstraints gc;
   public Emp()
  {
	//Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
	try{
	Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","system","2006");
	
	
Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);

	rs=st.executeQuery(" select eid,ename,sal,dname from e,dept where e.did=dept.did");
	
		}
		catch(Exception e){}
		
		setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
		

	
	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
	Dimension g= Toolkit.getDefaultToolkit().getScreenSize();
	setSize(g.width/2,g.height/2);
	setLocation(g.width/4,g.height/4);
   	l1=new JLabel("id");
	l2=new JLabel("name");
	l3=new JLabel("salary");
	l4=new JLabel("department");
	t1=new JTextField(10);
	t2=new JTextField(10);
	t3=new JTextField(10);
	t4=new JTextField(10);
	b1=new JButton("first");
	b2=new JButton("next");
	b3=new JButton("previous");
	b4=new JButton("last");
	b5=new JButton("new");
	b6=new JButton("modify");
	b7=new JButton("delete");
ImageIcon ei=new ImageIcon("C:\\Users\\PAVANI\\Pictures\\619539_close_delete_dismiss_exit_cancel_icon.png");

	b8=new JButton("exit");
 	l1.setForeground(Color.BLUE); 
	l2.setForeground(Color.BLUE);
	l3.setForeground(Color.BLUE); 
	l4.setForeground(Color.BLUE); 
	t1.setForeground(Color.BLUE); 
	t2.setForeground(Color.BLUE);
	t3.setForeground(Color.BLUE);
	t4.setForeground(Color.BLUE); 
 	b1.setForeground(Color.BLUE); 
	b2.setForeground(Color.BLUE); 
	b3.setForeground(Color.BLUE); 
	b4.setForeground(Color.BLUE);
 	b5.setForeground(Color.BLUE); 
	b6.setForeground(Color.BLUE); 
	b7.setForeground(Color.BLUE); 
	b8.setForeground(Color.BLUE);
	 
 
	l1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	l3.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	l4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t1.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
	t2.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t3.setFont(new Font("comic sans ms",Font.PLAIN,24));
	t4.setFont(new Font("comic sans ms",Font.PLAIN,24)); 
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
	addC(b1,5,1,1,1);
	addC(b2,5,2,1,1);
	addC(b3,5,3,1,1);
	addC(b4,5,4,1,1);
	addC(b5,6,1,1,1);
	addC(b6,6,2,1,1);
	addC(b7,6,3,1,1);
	addC(b8,6,4,1,1);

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
		new Emp();
	}*/
	public void textsEditable(boolean b)
	{
		t2.setEditable(b);
		t3.setEditable(b);
		t4.setEditable(b);
	}
	
  	public void setData()throws Exception
	{
	t1.setText(Integer.toString(rs.getInt(1)));
	t2.setText(rs.getString(2));
	t3.setText(Integer.toString(rs.getInt(3)));
	t4.setText(rs.getString(4));

	}
	public void ClearTexts(boolean b)
	{
 	 	t2.setText("");
 	 	t3.setText("");
 	 	t4.setText("");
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
		try{
		Statement st1=DataCon.con.createStatement();
		ResultSet rs1=st1.executeQuery("select max(eid) from e");
		rs1.next();
		int eid=rs1.getInt(1);
		eid++;
		t1.setText(Integer.toString(eid));
		Statement st2=DataCon.con.createStatement();
		ResultSet rs2=st2.executeQuery("select dname from dept");
		while(rs2.next())
		jcb.addItem(rs2.getString(1));
		}catch(Exception ee){}
		
	}
	if(e.getActionCommand().equals("Save"))
	{
		try{
   PreparedStatement pst1=DataCon.con.prepareStatement("select did from dept where dname=?");
		pst1.setString(1, jcb.getSelectedItem().toString());
		ResultSet rs1=pst1.executeQuery();
		rs1.next();
		int did=rs1.getInt(1);
		
	PreparedStatement pst=DataCon.con.prepareStatement("insert into e values(?,?,?,?)");
		pst.setInt(1,Integer.parseInt(t1.getText()));
		pst.setString(2,t2.getText());
		pst.setInt(3,Integer.parseInt(t3.getText()));
		pst.setInt(4,did);
		pst.executeUpdate();
		DataCon.con.commit();
		}catch(Exception ee){}
		   	b5.setText("New");
			b5.setMnemonic(KeyEvent.VK_W); 
			buttonsEnable(true);
			textsEditable(false);
			remove(jcb);	
			addC(t4,4,3,2,1);

	}
	if(e.getActionCommand().equals("modify"))
	{
		t2.setEditable(true);
		t3.setEditable(true);
		t2.setText("");
		t3.setText("");
		b6.setText("update");
		buttonsEnable(false);
		b6.setEnabled(true);
	}
	if (e.getActionCommand().equals("update")) 
	{
       b6.setText("Modify");
	       
 try (PreparedStatement pstd = DataCon.con.prepareStatement("update e set ename=?, sal=? where eid=?"))
	 {
        pstd.setString(1, t2.getText());
        pstd.setInt(2, Integer.parseInt(t3.getText()));
        pstd.setInt(3, Integer.parseInt(t1.getText()));
        pstd.executeUpdate();
        DataCon.con.commit();
        try (PreparedStatement selectStmt = DataCon.con.prepareStatement(
            "SELECT eid, ename, sal, dname FROM e, dept WHERE e.did = dept.did"
        )) {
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
    
  PreparedStatement pstd=DataCon.con.prepareStatement("delete from e where eid=?");
  pstd.setInt(1,Integer.parseInt(t1.getText().toString()));
  pstd.executeUpdate();
  DataCon.con.commit();
  rs=st.executeQuery("select eid,ename,sal,dname from e,dept where e.did=dept.did");
    rs.last();
    setData();

  
    }catch(Exception ee){} 
	
  }

	
	  
	if(e.getSource()==b8)
	{
       if(JOptionPane.showConfirmDialog(null,"ARE YOU SURE TO EXIT","Confirm",JOptionPane.YES_NO_OPTION)==JOptionPane.YES_OPTION)
	
 	System.exit(0);
	}


	
	
   }
    
}