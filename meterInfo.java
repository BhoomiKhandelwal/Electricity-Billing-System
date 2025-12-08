package electricity.biiling.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class meterInfo extends JFrame  implements ActionListener {

    JLabel meterNumber,meterNumberText,meterLoc,meterTyp , phaseCode,billTyp , day,note,note1;
    Choice meterLocCho , meterTypCho , phaseCodeCho,billTypCho;
    JButton submit;
String meternumber;
    meterInfo(String meternumber){
        super("Meter Information");
        this.meternumber= meternumber;



        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.LIGHT_GRAY);
        add(panel);

        JLabel heading  = new JLabel("Meter Information");
        heading.setBounds(180,10,200,20);
        heading.setFont(new Font("Tahome",Font.BOLD,20));
        panel.add(heading);


        meterNumber = new JLabel("Meter Number");
        meterNumber.setBounds(50,80,100,20);
        panel.add(meterNumber);

        meterNumberText = new JLabel(meternumber);
        meterNumberText.setBounds(180,80,150,20);
        panel.add(meterNumberText);





        meterLoc = new JLabel("Meter Location");
        meterLoc.setBounds(50,120,100,20);
        panel.add(meterLoc);

        meterLocCho = new Choice();
        meterLocCho.add("Outside");
        meterLocCho.add("Inside");
        meterLocCho.setBounds(180,120,150,20);
        panel.add(meterLocCho);



        meterTyp = new JLabel("Meter Type");
        meterTyp.setBounds(50,160,100,20);
        panel.add(meterTyp);

        meterTypCho = new Choice();
        meterTypCho.add("Electric Meter");
        meterTypCho.add("Solar Meter");
        meterTypCho.add("Smart Meter");
        meterTypCho.setBounds(180,160,150,20);
        panel.add(meterTypCho);



        phaseCode = new JLabel(" Phase Code");
        phaseCode.setBounds(50,200,100,20);
        panel.add( phaseCode);

        phaseCodeCho = new Choice();
        phaseCodeCho.add("011");
        phaseCodeCho.add("022");
        phaseCodeCho.add("033");
        phaseCodeCho.add("044");
        phaseCodeCho.add("055");
        phaseCodeCho.add("066");
        phaseCodeCho.add("077");
        phaseCodeCho.add("088");
        phaseCodeCho.add("099");
        phaseCodeCho.setBounds(180,200,150,20);
        panel.add( phaseCodeCho);

        billTyp = new JLabel(" Bill Type");
        billTyp.setBounds(50,240,100,20);
        panel.add( billTyp);

        billTypCho = new Choice();
        billTypCho.add("Normal");
        billTypCho.add("Industrial");
        billTypCho.setBounds(180,240,150,20);
        panel.add(billTypCho);

        day = new JLabel(" 30 Days Billing  Time.....");
        day .setBounds(50,280,150,20);
        panel.add( day );

        note = new JLabel(" Note:- ");
        note .setBounds(50,320,100,20);
        panel.add( note );

        note1 = new JLabel(" By default bill is calculated for 30 days only . ");
        note1 .setBounds(50,340,300,20);
        panel.add( note1 );

        submit = new JButton("Submit");
        submit.setBounds(190,390,100,30);
        submit.setBackground(Color.pink);
        submit.setForeground(Color.BLACK);
        submit.addActionListener(this);
        panel.add(submit);

        setLayout(new BorderLayout());
        add(panel,"Center");

        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icon/icon/details.png"));
        Image i2 = i1.getImage().getScaledInstance(230,200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel imgLable = new JLabel(i3);
        add(imgLable,"East");










        setSize(700,500);
        setLocation(300,100);
        setVisible(true);


    }

    @Override
    public void actionPerformed(ActionEvent e) {
if (e.getSource()==submit){
    String smeterNum = meternumber;
    String smeterLoc = meterLocCho.getSelectedItem();
    String smeterTyp = meterTypCho.getSelectedItem();
    String sphaseCode = phaseCodeCho.getSelectedItem();
    String sbillType = billTypCho.getSelectedItem();
    String sday ="30";

    String query_meterInfo = "insert into meter_info values('"+smeterNum+"','"+smeterLoc+"','"+smeterTyp+"','"+sphaseCode+"','"+sbillType+"','"+sday+"')";
    try {
database c = new database();
        c.statement.executeUpdate(query_meterInfo);
JOptionPane.showMessageDialog(null,"Meter Information Submitted Successfully");
setVisible(false);
    } catch (Exception E){
        E.printStackTrace();
    }
}else {
    setVisible(false);
}
    }

    public static void main(String[] args) {
        new meterInfo("");
    }
}
