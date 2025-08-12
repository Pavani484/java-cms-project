import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.sql.*;

public class llnewemp extends JFrame implements ActionListener {
    JMenuBar mb;
    JMenu adm;
    JLabel l1, l2, l3, l4, l5, l6, l7;
    JTextField t1, t2, t3, t4, t5, t6, t7;
    JButton b1, b2;
    GridBagConstraints gc;
    ResultSet rs;
    Connection con;

    public llnewemp() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "system", "2006");
            Statement st = con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            rs = st.executeQuery("select eid, ename, efname, emname, eemail, emobile, eaddress from lemp");
        } catch (Exception e) {
            e.printStackTrace();
        }

        JLabel image = new JLabel(new ImageIcon("C:\\Users\\PAVANI\\Documents\\wood1.jpg"));
        setContentPane(image);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setUndecorated(true);
        Dimension d = Toolkit.getDefaultToolkit().getScreenSize();
        setSize(800, 560);
        setLocation(d.width / 4, d.height / 4);
        setLayout(new GridBagLayout());
        gc = new GridBagConstraints();

        l1 = new JLabel("Employee Id");
        l2 = new JLabel("Employee Name");
        l3 = new JLabel("Father Name");
        l4 = new JLabel("Mother Name");
        l5 = new JLabel("Email");
        l6 = new JLabel("Mobile no.");
        l7 = new JLabel("Address");

        t1 = new JTextField(10);
        t2 = new JTextField(10);
        t3 = new JTextField(10);
        t4 = new JTextField(10);
        t5 = new JTextField(10);
        t6 = new JTextField(10);
        t7 = new JTextField(10);

        b1 = new JButton("save");
        b2 = new JButton("cancel");

        b1.addActionListener(this);
        b2.addActionListener(this);

        adm = new JMenu("Employee Login Form");

        // Setting fonts for labels and fields
        Font font = new Font("comic sans ms", Font.PLAIN, 18);
        l1.setFont(font);
        l2.setFont(font);
        l3.setFont(font);
        l4.setFont(font);
        l5.setFont(font);
        l6.setFont(font);
        l7.setFont(font);
        t1.setFont(font);
        t2.setFont(font);
        t3.setFont(font);
        t4.setFont(font);
        t5.setFont(font);
        t6.setFont(font);
        t7.setFont(font);
        b1.setFont(font);
        b2.setFont(font);

        adm.setFont(font);
        adm.setForeground(Color.BLUE);
        b1.setForeground(Color.BLACK);
        b2.setForeground(Color.BLACK);

        mb = new JMenuBar();
        mb.add(Box.createHorizontalGlue());
        mb.add(adm);
        mb.add(Box.createHorizontalGlue());

        setJMenuBar(mb);

        // Add components to the layout
        addC(l1, 1, 1, 1, 1);
        addC(t1, 1, 2, 1, 1);
        addC(l2, 2, 1, 1, 1);
        addC(t2, 2, 2, 1, 1);
        addC(l3, 3, 1, 1, 1);
        addC(t3, 3, 2, 1, 1);
        addC(l4, 4, 1, 1, 1);
        addC(t4, 4, 2, 1, 1);
        addC(l5, 5, 1, 1, 1);
        addC(t5, 5, 2, 1, 1);
        addC(l6, 6, 1, 1, 1);
        addC(t6, 6, 2, 1, 1);
        addC(l7, 7, 1, 1, 1);
        addC(t7, 7, 2, 1, 1);
        addC(b1, 9, 1, 1, 1);
        addC(b2, 9, 2, 1, 1);

        setVisible(true);
    }

    public void addC(Component cc, int r, int c, int w, int h) {
        gc.gridx = c;
        gc.gridy = r;
        gc.gridwidth = w;
        gc.gridheight = h;
        gc.fill = GridBagConstraints.BOTH;
        add(cc, gc);
    }

    public static void main(String a[]) {
        new llnewemp();
    }

    public void textsEditable(boolean b) {
        t2.setEditable(b);
        t3.setEditable(b);
        t4.setEditable(b);
        t5.setEditable(b);
        t6.setEditable(b);
        t7.setEditable(b);
    }

    public void buttonsEnable(boolean b) {
        b1.setEnabled(b);
        b2.setEnabled(b);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            try {
                PreparedStatement pst = con.prepareStatement("insert into lemp values(?,?,?,?,?,?,?)");
                pst.setInt(1, Integer.parseInt(t1.getText()));
                pst.setString(2, t2.getText());
                pst.setString(3, t3.getText());
                pst.setString(4, t4.getText());
                pst.setString(5, t5.getText());
                pst.setInt(6, Integer.parseInt(t6.getText()));
                pst.setString(7, t7.getText());
                pst.executeUpdate();
                con.commit();
            } catch (Exception ee) {
            JOptionPane.showMessageDialog(null,"Data is Sucessfully Updated","Information",JOptionPane.INFORMATION_MESSAGE);	
	
            }
        } else if (e.getSource() == b2) {
                      dispose();
        }
    }
}
