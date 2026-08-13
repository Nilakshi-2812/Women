/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db_operation;

import java.sql.ResultSet;
import java.sql.Statement;
import women_nutrition.View_Women_Nutrition_Details_Frame;


/**
 *
 * @author admin
 */
public class View_Women_Nutrition 
{
    public void get_Nutrition_Detail()
    {
        try
        {
            Statement st1=new DBDriver().getStatement();
            Statement st2=new DBDriver().getStatement();

            String query="select * from women_nutrition_info";
            ResultSet rs1=st1.executeQuery(query);
            ResultSet rs2=st2.executeQuery(query);
            
            int row=0;
            while(rs1.next())
            {
                row++;
            }
            
            String data[][]=new String[row][7];
            int i=0;
            
            while(rs2.next())
            {
                String srno=rs2.getString(1);
                data[i][0]=srno;
                String name=rs2.getString(2);
                data[i][1]=name;
                String mobile=rs2.getString(3);
                data[i][2]=mobile;
                String email=rs2.getString(4);
                data[i][3]=email;
                String age=rs2.getString(5);
                data[i][4]=age;
                String gender=rs2.getString(6);
                data[i][5]=gender;
                String maretial_status=rs2.getString(7);
                data[i][6]=maretial_status;
                
                i++;
            }
            View_Women_Nutrition_Details_Frame.data=data;
        }
        catch(Exception ex)
        {
            System.out.println("Exception is:"+ex );
        }
    }
}
