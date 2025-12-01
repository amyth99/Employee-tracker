package Employee_tracker;

import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;


public class View_Attendance_single extends JFrame
{
    JTable t;
    String x[]={"Employee ID","Name","Email","First Half","Second Half", "date"};
    String y[][] = new String [20][6];
    int i=0,j=0;
    Font f,f1;
    int count=0;
    
    View_Attendance_single (String eid)
    {
        super("Particular Employee attendance records");
        setSize(1480,400);
        setLocation(0,10);
        f=new Font ("MS UI Gothic",Font.BOLD,17); 
        try
        {
            ConnectClass obj=new ConnectClass();
            String q="select * from attendance where eid='"+eid+"'";
            ResultSet rest = obj.stm.executeQuery(q);
            while(rest.next()) 
            {
                count++;
                y[i][j++]=rest.getString("eid");
                y[i][j++]=rest.getString("name");
                y[i][j++]=rest.getString("Email");
                y[i][j++]=rest.getString("first_half");
                y[i][j++]=rest.getString("second_half");
                y[i][j++]=rest.getString("day_date");
                i++;
                j=0;   
            }
            if(count==0)
            {
                JOptionPane.showMessageDialog(null,"No Record found.");
            }
            else
            {
                t=new JTable(y,x);
                t.setBackground(Color.WHITE);
                t.setForeground(Color.BLACK);
                t.setFont(f);
                setSize(1480,400);
                setLocation(0,10);
                JScrollPane js=new JScrollPane(t);
                add (js);
            }
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
    }
}
