import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class CMS1 extends JFrame implements ActionListener
{
    	GridBagConstraints gc;
    	JButton b1, b2, b3,b4;
	JLabel l1;
   	 public CMS1() 
	{
       setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        Dimension g = Toolkit.getDefaultToolkit().getScreenSize();

        setSize(g.width, g.height);
        GridBagLayout layout = new GridBagLayout();
        gc = new GridBagConstraints();
        JPanel p = new JPanel(layout);
	l1=new JLabel();
        b1 = new JButton("Employee Management System");
        b2 = new JButton("Student Management System");
        b3 = new JButton("Library Management System");
	b4=new JButton("lab Management System");
        JLabel imageLabel1 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\sgdc1.jpg"));
        JLabel imageLabel2 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\mm.jpg"));
        JLabel imageLabel3 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\s11.jpg"));
        JLabel imageLabel4 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\lms.jpg"));
	JLabel imageLabel5 = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\lab13.jpg"));

        addC(p, imageLabel1, 0, 0, 1, 1);			
        addC(p, imageLabel2, 1, 0, 1, 1);
        addC(p, b1, 2, 0, 1, 1);				
        addC(p, imageLabel3, 3, 0, 1, 1);
        addC(p, b2, 4, 0, 1, 1);
        addC(p, imageLabel4, 5, 0, 1, 1);
        addC(p, b3, 6, 0, 1, 1);
	addC(p, imageLabel5, 7, 0, 1, 1);
        addC(p, b4, 8, 0, 1, 1);
	addC(p,l1,9,0,1,1);
	p.setBackground(Color.PINK);
        b1.setFont(new Font("Comic Sans MS", Font.PLAIN, 24));
        b2.setFont(new Font("Comic Sans MS", Font.PLAIN, 24));
        b3.setFont(new Font("Comic Sans MS", Font.PLAIN, 24));
	b4.setFont(new Font("Comic Sans MS", Font.PLAIN, 24));
        b1.setForeground(Color.MAGENTA);
        b2.setForeground(Color.ORANGE);
        b3.setForeground(Color.BLACK);
	 b4.setForeground(Color.BLUE);
        JScrollPane sp = new JScrollPane(p);
        sp.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        add(sp);
	
	b1.addActionListener(this);
	b2.addActionListener(this);
	b3.addActionListener(this);
	b4.addActionListener(this);

        setVisible(true);
    }
        public void addC(JPanel p, Component cc, int r, int c, int w, int h) 
	{
        gc.gridx = c;
        gc.gridy = r;
        gc.gridwidth = w;
        gc.gridheight = h;
        gc.fill = GridBagConstraints.BOTH;
	gc.insets = new Insets(10, 10, 10, 10);
        p.add(cc, gc);
        }
    	public static void main(String[] args) 
	{
        new CMS1();
    	}
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==b1)
		{
			new cms();
		}
		if(e.getSource()==b2)
		{
			new sms();
		}
		if(e.getSource()==b3)
		{
			new lm();
		}
		if(e.getSource()==b4)
		{
			new lab();
		}

		
	}
	
}
