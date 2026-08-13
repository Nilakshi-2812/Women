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
//sr_no, child_name, parent_name, mobile_number, email_id, age_in_months, gender, height, weight, bmi, date, injection1, injection2, injection3, injection4, injection5, injection6, injection7, injection8, injection9, injection10, injection11, injection12, injection13, injection14, injection15, injection16, injection17
public class Child_Nutrition_Data_Updator 
{
    public boolean isChildDataUpdated(Statement st, String sr_no, String childname,String parentname,String mobile,String email,String age,String gender,String height,String weight,String bmi,String date,String inj1,String inj2,String inj3,String inj4,String inj5,String inj6,String inj7,String inj8,String inj9,String inj10,String inj11,String inj12,String inj13,String inj14,String inj15,String inj16,String inj17)
    {
        boolean flag=false;
        try
        {
            String query="update child_nutrition_info set child_name='"+childname+"',parent_name='"+parentname+"',mobile_number='"+mobile+"',email_id='"+email+"',age_in_months='"+age+"',gender='"+gender+"',height='"+height+"',weight='"+weight+"',bmi='"+bmi+"',date='"+date+"',injection1='"+inj1+"',injection2='"+inj2+"',injection3='"+inj3+"',injection4='"+inj4+"',injection5='"+inj5+"',injection6='"+inj6+"',injection7='"+inj7+"',injection8='"+inj8+"',injection9='"+inj9+"',injection10='"+inj10+"',injection11='"+inj11+"',injection12='"+inj12+"',injection13='"+inj13+"',injection14='"+inj14+"',injection15='"+inj15+"',injection16='"+inj16+"',injection17='"+inj17+"' where sr_no='"+sr_no+"'";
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
