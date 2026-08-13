/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db_operation;

import child.View_Child_Nutrition_Frame;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 *
 * @author admin
 */
public class View_Child_Nutrition_Details
{
    public void getChildData()
    {
        try
        {
            Statement st1=new DBDriver().getStatement();
            Statement st2=new DBDriver().getStatement();
            String query="select * from child_nutrition_info";
            ResultSet rs1=st1.executeQuery(query);
            ResultSet rs2=st2.executeQuery(query);
            
            int row=0;
            while(rs1.next())
            {
                row++;
            }
            int i=0;
            String data[][]=new String[row][7];
            while(rs2.next())
            {
                String sr_no=rs2.getString(1);
                data[i][0]=sr_no;
                String child_name=rs2.getString(2);
                data[i][1]=child_name;
                String parent_name=rs2.getString(3);
                data[i][2]=parent_name;
                String mobile=rs2.getString(4);
                data[i][3]=mobile;
                String email=rs2.getString(5);
                data[i][4]=email;
                String age=rs2.getString(6);
                data[i][5]=age;
                String gender=rs2.getString(7);
                data[i][6]=gender;
                
                i++;
            }
            View_Child_Nutrition_Frame.data=data;
        }
        catch(Exception ex)
        {
            System.out.println("Exception is: "+ex);
        }
    }
}
