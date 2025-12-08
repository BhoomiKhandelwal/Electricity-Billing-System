package electricity.biiling.system;

import net.proteanit.sql.DbUtils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.ResultSet;

public class deposit_deatils extends JFrame implements ActionListener {
    Choice searchMeterCho,searchMonthCho;
    JTable table;
    JButton search,print ,close;
     deposit_deatils(){

        super("Deposit Details");
        getContentPane().setBackground(new Color(214,195,247));
        setSize(700,500);
        setLocation(300,100);
        setLayout(null);

        JLabel searchMeter = new JLabel("Search By Meter Number");
        searchMeter.setBounds(20,20,150,20);
        add(searchMeter);

        searchMeterCho = new Choice();
        searchMeterCho.setBounds(180,20,150,20);
        add(searchMeterCho);

        try{
            database c = new database();
            ResultSet resultSet = c.statement.executeQuery("select * from bill");
            while (resultSet.next()){
                searchMeterCho.add(resultSet.getString("meter_no"));
            }
        }catch (Exception E){
            E.printStackTrace();
        }


        JLabel MonthName = new JLabel("Search By Month");
         MonthName.setBounds(400,20,100,20);
        add(MonthName);

        searchMonthCho = new Choice();
         searchMonthCho.add("January");
         searchMonthCho.add("February");
         searchMonthCho.add("March");
         searchMonthCho.add("April");
         searchMonthCho.add("May");
         searchMonthCho.add("June");
         searchMonthCho.add("July");
         searchMonthCho.add("August");
         searchMonthCho.add("September");
         searchMonthCho.add("October");
         searchMonthCho.add("November");
         searchMonthCho.add("December");
        searchMonthCho.setBounds(520,20,150,20);
        add(searchMonthCho);




        table = new JTable();
        try {
            database c = new database();
            ResultSet resultSet = c.statement.executeQuery("select * from bill");
            table.setModel(DbUtils.resultSetToTableModel(resultSet));


        }catch (Exception E){
            E.printStackTrace();
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBounds(0,100,700,500);
        scrollPane.setBackground(Color.WHITE);
        add(scrollPane);

        search = new JButton("Search");
        search.setBounds(20,70,80,20);
        search.setBackground(Color.pink);
        search.setForeground(Color.BLACK);
        search.addActionListener(this);
        add(search);


        print = new JButton("Print ");
        print.setBounds(120,70,80,20);
        print.setBackground(Color.pink);
        print.setForeground(Color.BLACK);
        print.addActionListener(this);
        add(print);

        close  = new JButton("Close ");
        close.setBounds(590,70,80,20);
        close.setBackground(Color.pink);
        close.setForeground(Color.BLACK);
        close.addActionListener(this);
        add(close);






        setVisible(true);

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource()==search){
            String query_search = "select * from bill where meter_no = '"+searchMeterCho.getSelectedItem()+"' and month = '"+searchMonthCho.getSelectedItem()+"'";
            try {
                database c = new database();
                ResultSet resultSet = c.statement.executeQuery(query_search);
                table.setModel(DbUtils.resultSetToTableModel(resultSet));

            }catch (Exception E){
                E.printStackTrace();
            }
        } else if (e.getSource()==print) {
            try {
                table.print();
            } catch (Exception E) {
                E.printStackTrace();
            }

        }else {
            setVisible(false);
        }
    }


    public static void main(String[] args) {
        new deposit_deatils();
    }
}
