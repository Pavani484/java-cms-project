import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class BookCategory extends JFrame implements ActionListener
{
     GridBagConstraints gc;	
     JMenuBar mb;
     JMenu bc;
     JButton b1;
     JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12;
    // JTextField t1,t2,t3,t4,t5,t6,t8;		
     public BookCategory()
  {	//getContentPane().setBackground(Color.PINK);
	JPanel p = new JPanel();
	p.setLayout(new BoxLayout(p, BoxLayout.Y_AXIS));
        JPanel sp=new JPanel(new GridLayout(9,4,10,10));

	setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
	Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
	setLayout(new GridBagLayout());
	gc=new GridBagConstraints();
 	setSize(d.width/2,d.height/2);
	setLocation(d.width/4,d.height/4);
	setUndecorated(true);
	
	mb=new JMenuBar();
	bc=new JMenu("Book Category");
	setJMenuBar(mb);
	bc.setFont(new Font("comic sans ms",Font.PLAIN,15));
	mb.add(bc);
	JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT)); 
        JButton b1 = new JButton("Add+");
        p.add(b1);
        add(p);
	l1=new JLabel("Category Id");
	l2=new JLabel("Category name");
	l3=new JLabel("Computers");
	l4=new JLabel("Maths");
	l5=new JLabel("Literature");
	l6=new JLabel("Life Sciences");
	l7=new JLabel("Competitive");
	l8=new JLabel("Physics");
	l9=new JLabel("Electronics");
	l10=new JLabel("Commerce & Management");
	l11=new JLabel("Statistics");
	l12=new JLabel("General Books");
	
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
	
	l1.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l2.setFont(new Font("comic sans ms",Font.PLAIN,20));
	l3.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l4.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l5.setFont(new Font("comic sans ms",Font.PLAIN,20));
	l6.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l7.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l8.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l9.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l10.setFont(new Font("comic sans ms",Font.PLAIN,20));
	l11.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	l12.setFont(new Font("comic sans ms",Font.PLAIN,20)); 
	addC(l1,1,1,1,1);
	addC(l2,2,1,1,1);
	addC(l3,3,1,1,1);
	addC(l4,4,1,1,1);
	addC(l5,5,1,1,1);
	addC(l6,6,1,1,1);
	addC(l7,7,1,1,1);
	addC(l8,8,1,1,1);
	addC(l9,9,1,1,1);
	addC(l10,10,1,1,1);
	addC(l11,11,1,1,1);
	addC(l12,12,1,1,1);
	b1.addActionListener(this);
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
 	new BookCategory();
  }
  public void actionPerformed(ActionEvent e)
  {
	if(e.getSource()==b1)
	{
		new add();	
	}
  }
}


