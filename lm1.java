import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.imageio.ImageIO;

public class lm1 extends JFrame implements ActionListener
	 {
	GridBagConstraints   gc;
     JMenuBar mb;
     JMenu lm;
    JButton  b,b1,b2,b3,b4,b5,b6,b7,b8,b9,b10,b11,b12,b13,b14,b15;
	JPanel p,bl;
   	JComboBox jcb;

    public lm1() {
      
    	mb=new JMenuBar();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       // setLocationRelativeTo(null);
	
       
         p = new JPanel(new GridBagLayout());
         gc = new GridBagConstraints();
        try{
	 Image img = ImageIO.read(new File("C:\\Users\\PAVANI\\Documents\\library1.jpg"));
	ImageIcon icon = new ImageIcon(img.getScaledInstance(1520,1084, Image.SCALE_SMOOTH));
        JLabel background = new JLabel(icon);
	setContentPane(background);
        
	 setExtendedState(JFrame.MAXIMIZED_BOTH);  // Full screen
          setUndecorated(true);  
          setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}catch(Exception e){}
	jcb=new JComboBox();
	lm=new JMenu("Library Management System");
	lm.setForeground(Color.MAGENTA);
	lm.setFont(new Font("comic sans ms",Font.PLAIN,24));
	mb=new JMenuBar();
 	mb.add(Box.createHorizontalGlue()); 
 	mb.add(lm);
	 mb.add(Box.createHorizontalGlue()); 
	 setJMenuBar(mb);
         
        setLayout(new BorderLayout());
        bl = new JPanel();
        bl.setLayout(new GridLayout(4, 4, 10, 10));
        bl.setOpaque(false);         
        
        b1= new JButton(" Student View");
	b2=new JButton("Employee View");
	b3=new JButton("New Employee");
        b4= new JButton("New Book");
        b = new JButton("Login");
       b5 = new JButton("Issue Book");
       b6 = new JButton("Return Book");
       b7 = new JButton("Logout");
	  b8 = new JButton("Available Books");
       b9 = new JButton("Issued Books");
       b10 = new JButton("Returned Books");
       b11= new JButton("Back");
	b12=new JButton("Employee Issue");
	b13=new JButton("Employee Issued books");
	b14=new JButton("Employee Return");
	b15=new JButton("Employee Returned books");

        // Add action listeners for each button
      b1.addActionListener(this);
       b2.addActionListener(this);
       b3.addActionListener(this);
     b4.addActionListener(this);
        b5.addActionListener(this);
   	b.addActionListener(this);
   	b6.addActionListener(this);
	b7.addActionListener(this);
   	  b8.addActionListener(this);
   	b9.addActionListener(this);
   	b10.addActionListener(this);
	b11.addActionListener(this);
	 b12.addActionListener(this);
   	b13.addActionListener(this);
   	b14.addActionListener(this);
	b15.addActionListener(this);

	b1.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b2.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b3.setFont(new Font("comic sans ms",Font.PLAIN,18));
 b4.setFont(new Font("comic sans ms",Font.PLAIN,18));
b5.setFont(new Font("comic sans ms",Font.PLAIN,18));
b.setFont(new Font("comic sans ms",Font.PLAIN,18));
b6.setFont(new Font("comic sans ms",Font.PLAIN,18));
b7.setFont(new Font("comic sans ms",Font.PLAIN,18));
b8.setFont(new Font("comic sans ms",Font.PLAIN,18));
b9.setFont(new Font("comic sans ms",Font.PLAIN,18));
b10.setFont(new Font("comic sans ms",Font.PLAIN,18));
b11.setFont(new Font("comic sans ms",Font.PLAIN,18));
b12.setFont(new Font("comic sans ms",Font.PLAIN,18));
b13.setFont(new Font("comic sans ms",Font.PLAIN,18));
b14.setFont(new Font("comic sans ms",Font.PLAIN,18));
b15.setFont(new Font("comic sans ms",Font.PLAIN,18));

	bl.add(jcb);
	bl.add(b);
        bl.add(b1);
        bl.add(b2);
       
        bl.add(b3);
        bl.add(b4);
        bl.add(b5);
	 bl.add(b6);
        bl.add(b7);
	 bl.add(b8);
        bl.add(b9);
	 bl.add(b10);
        bl.add(b11);
	 bl.add(b12);
        bl.add(b13);
	 bl.add(b14);
        bl.add(b15);

       
	
         add(bl, BorderLayout.NORTH);
	b1.setEnabled(false);
	b2.setEnabled(false);
	b3.setEnabled(false);
	b4.setEnabled(false);
	b5.setEnabled(false);
	b7.setEnabled(false);
	b6.setEnabled(false);
	b8.setEnabled(false);
	b9.setEnabled(false);
	b10.setEnabled(false);
	b11.setEnabled(false);
	b12.setEnabled(false);
	b13.setEnabled(false);
	b14.setEnabled(false);
	b15.setEnabled(false);

        setVisible(true);
    }

       public static void main(String[] args)
	 {
     	new lm1();
         }
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b)
	{
		//new ADMIN(this);
		
		
	}
		if(e.getSource()==b1)
	{
		new lstu();
		b5.setEnabled(true);
		b9.setEnabled(true);
		b14.setEnabled(false);
		b15.setEnabled(false);
		b12.setEnabled(false);
		b13.setEnabled(false);

	}
		if(e.getSource()==b2)
	{
		new llemp();
		
		
	}
	if(e.getSource()==b3)
	{
		new llnewemp();
		b12.setEnabled(true);
		b13.setEnabled(true);
		b5.setEnabled(false);
		b9.setEnabled(false);
		b6.setEnabled(false);
		b10.setEnabled(false);

	}
	if(e.getSource()==b4)
	{
		new add();
	}
	if(e.getSource()==b5)
	{
		new issue();
		b6.setEnabled(true);
		b1.setEnabled(true);
		b2.setEnabled(true);
		b3.setEnabled(true);
		b4.setEnabled(false);
		b5.setEnabled(false);
		b9.setEnabled(true);
		b10.setEnabled(true);
	}

	if(e.getSource()==b6)
	{
		new ret();
		b6.setEnabled(false);
	}
	if(e.getSource()==b7)
	{
		//dispose();
		b.setEnabled(true);
		b7.setEnabled(false);
		b1.setEnabled(false);
		b2.setEnabled(false);
		b3.setEnabled(false);
		b4.setEnabled(false);
		b5.setEnabled(false);
		b6.setEnabled(false);
		b7.setEnabled(false);
		b8.setEnabled(false);
		b9.setEnabled(false);
		b10.setEnabled(false);
		b11.setEnabled(true);
		b12.setEnabled(false);
		b13.setEnabled(false);
		b14.setEnabled(false);
		b15.setEnabled(false);
	

	}
		if(e.getSource()==b8)
	{
		new bookview();
	}
	if(e.getSource()==b9)
	{
		new issued();
	}
	if(e.getSource()==b10)
	{
		
		new returned();

	}
	if(e.getSource()==b11)
	{
		dispose();
	}
	if(e.getSource()==b12)
	{
		new eissue();
		b14.setEnabled(true);
		b15.setEnabled(true);
		b1.setEnabled(false);
		b2.setEnabled(false);
		b3.setEnabled(true);
		b4.setEnabled(false);
		b12.setEnabled(false);

		}
	if(e.getSource()==b13)
	{
		
		new eissued();
	}
	if(e.getSource()==b14)
	{
		new eret();
	}
	if(e.getSource()==b15)
	{
		
		new ereturned();
	}


	}
}
