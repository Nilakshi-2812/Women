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
public class Women_Nutrition_Data_Insertor 
{
    public boolean isWomen_Nutrition_Data_Inserted(Statement st, String sr_no, String name, String mobile, String email, String age, String gender, String maretial_status, String height, String weight, String bmi, String physical_activity, String dietary_preference, String menstrual_cycle, String preganancy_status, String monopausal_status, String chronic_disease, String sleep_patteren, String date)
    {
        boolean flag=false;
        try
        {
            String query="insert into women_nutrition_info values('"+sr_no+"','"+name+"','"+mobile+"', '"+email+"','"+age+"','"+gender+"','"+maretial_status+"','"+height+"','"+weight+"','"+bmi+"','"+physical_activity+"','"+dietary_preference+"','"+menstrual_cycle+"','"+preganancy_status+"','"+monopausal_status+"','"+chronic_disease+"','"+sleep_patteren+"','"+date+"')";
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
