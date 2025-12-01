package Employee_tracker;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class Generate_PaySlip extends JFrame implements ActionListener
{
    JButton bt1, bt2;
    JLabel l1,l2,l3,l4,l5,l6;
    JTextArea ta;
    Choice ch1, ch2,ch3;
    JPanel p1;
    Font f;
         
     Generate_PaySlip()
     {
         super("Generate Pay Slip");
         setSize(500,500);
         setLocation(100,100);
         setResizable(false);
         
         f= new Font("arial", Font.BOLD,16);
         
         l1=new JLabel("Employee ID");
         l2=new JLabel("Month");
         l3=new JLabel("Year");
         
         l1.setFont(f);
         l2.setFont(f);
         l3.setFont(f);
         
         ch1=new Choice();
         ch2=new Choice();
         ch3=new Choice();
         
         try
         {
             ConnectClass obj = new ConnectClass();
             String q="select * from employee";
             ResultSet rest=obj.stm.executeQuery(q);
             while(rest.next())
             {
                 ch1.add(rest.getString("eid"));
             }
         }
         catch(Exception ex)
         {
             ex.printStackTrace();
         }
         
         ch2.add("January");
         ch2.add("February");
         ch2.add("March");
         ch2.add("April");
         ch2.add("May");
         ch2.add("June");
         ch2.add("July");
         ch2.add("August");
         ch2.add("September");
         ch2.add("October");
         ch2.add("November");
         ch2.add("December");
         
         ch3.add("2016");
         ch3.add("2017");
         ch3.add("2018");
         ch3.add("2019");
         ch3.add("2020");
         ch3.add("2021");
         ch3.add("2022");
         ch3.add("2023");
         ch3.add("2024");
         
         ch1.setFont(f);
         ch2.setFont(f);
         ch3.setFont(f);
         
         bt1= new JButton("Print");
         bt1.setBackground(Color.BLACK);
         bt1.setForeground(Color.WHITE);
         bt1.addActionListener(this);
         bt1.setFont(f);
         
         bt2= new JButton("Close");
         bt2.setBackground(Color.BLACK);
         bt2.setForeground(Color.WHITE);
         bt2.addActionListener(this);
         bt2.setFont(f);
         
         p1=new JPanel();
         p1.setLayout(new GridLayout(4,2,10,10));
         p1.add(l1);
         p1.add(ch1);
         p1.add(l2);
         p1.add(ch2);
         p1.add(l3);
         p1.add(ch3);
         p1.add(bt1);
         p1.add(bt2);
         
         ta=new JTextArea();
         JScrollPane sp=new JScrollPane(ta);
         ta.setEditable(false);
         ta.setFont(f);
         
         setLayout(new BorderLayout ());
         add(sp, "Center");
         add(p1,"South");
     }
     public void actionPerformed(ActionEvent e)
     {
         if(e.getSource()==bt1)
         {
             ta.setText("------------Pay Slip------------");
             try
             {
                ConnectClass obj1=new ConnectClass();
                String id=ch1.getSelectedItem();
                String month_year=ch2.getSelectedItem()+" "+ch3.getSelectedItem();
                String q1="select* from employee where eid='"+id+"'";
                ResultSet rest1=obj1.stm.executeQuery(q1);
                while(rest1.next())
                {
                    ta.append("\n\nEmployee ID : "+Integer.parseInt(rest1.getString("eid")));
                    ta.append("\nEmployee Name : "+rest1.getString("name"));
                    ta.append("\nEmployee Email : "+rest1.getString("email"));
                    ta.append("\n------------\n\n");
                     
                 }
                
                String q2="select * from salary where month_year='"+month_year+"' and Eid='"+id+"'";
                ResultSet rest2=obj1.stm.executeQuery(q2);
                if(rest2.next()==false)
                {
                    ta.append("\n-----------------------------------------------\n\n");
                    ta.append("Record not found for this month and year.\n");
                    ta.append("\n-----------------------------------------------------\n\n");
                    ta.append("Please add the salary of this month and year for this record.\n");
                }
                else
                {
                    ta.append("\n\nHRA : "+Float.parseFloat(rest2.getString("hra")));
                        ta.append("\n\nDA : "+Float.parseFloat(rest2.getString("da")));
                        ta.append("\n\nMED : "+Float.parseFloat(rest2.getString("mid")));
                        ta.append("\n\nPF : "+Float.parseFloat(rest2.getString("pf")));
                        ta.append("\n\nBASIC SALARY : "+Float.parseFloat(rest2.getString("basic")));
                    ta.append("\n-------------------------------------\n\n");
                    
                    float gross_salary=Float.parseFloat(rest2.getString("hra"))+Float.parseFloat(rest2.getString("da"))+Float.parseFloat(rest2.getString("mid"))+Float.parseFloat(rest2.getString("pf"))+Float.parseFloat(rest2.getString("basic"));
                    double tax=(gross_salary*2.1)/100;
                    ta.append("\nGross Salary : "+gross_salary);
                    ta.append("\nTotal : "+gross_salary);
                    ta.append("\nTax 2.1% of salary :"+tax);
                }
          
                 
            }
            catch(Exception exx)
            {
                exx.printStackTrace();
            }
         }
         if(e.getSource()==bt2)
         {
             JOptionPane.showMessageDialog(null,"Are you sure?");
             setVisible(false);
         }
     }
     public static void main(String[] args)
     {
         new Generate_PaySlip().setVisible(true);
     }
}
