/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db_operation;

import java.sql.Statement;

/**
 *
 * @author admin
 */
public class Child_Nutrition_Data_Insertor 
{
    public boolean isChildDataInserted(Statement st, String sr_no, String childname,String parentname,String mobile,String email,String age,String gender,String height,String weight,String bmi,String date,String inj1,String inj2,String inj3,String inj4,String inj5,String inj6,String inj7,String inj8,String inj9,String inj10,String inj11,String inj12,String inj13,String inj14,String inj15,String inj16,String inj17)
    {
        boolean flag=false;
        try
        {
            String query="insert into child_nutrition_info values('"+sr_no+"','"+childname+"','"+parentname+"','"+mobile+"','"+email+"','"+age+"','"+gender+"','"+height+"','"+weight+"','"+bmi+"','"+date+"','"+inj1+"','"+inj2+"','"+inj3+"','"+inj4+"','"+inj5+"','"+inj6+"','"+inj7+"','"+inj8+"','"+inj9+"','"+inj10+"','"+inj11+"','"+inj12+"','"+inj13+"','"+inj14+"','"+inj15+"','"+inj16+"','"+inj17+"')";
            int x=st.executeUpdate(query);
            if(x>0)
                flag=true;
            else
                flag=false;
        }
        catch(Exception ex)
        {
            System.out.println("Exception is: "+ex);
        }
        return flag;
    }
}
