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
//Sr_no, name, mobile_number, email_id, age, gender, maretial_status, height, weight, bmi, physical_activity, dietary_preferences, menstrual_cycle, pregenancy_status, menopausal_status, chronic_disease, sleep_patteren, date
public class Edit_Women_Nutrition_Details 
{
    public boolean isEdit_Women_Nutrition_Details_Update(Statement st, String sr_no,String name,String mobile,String email, String age, String gender, String maretial_status,String height,String weight,String bmi, String physical_activity,String dietary_preferences,String menstrual_status,String preganacy_status, String monopausal_status, String chronic_disease, String sleep_pattern, String date)
    {
        boolean flag=false;
        try
        {
            String query="update women_nutrition_info set name='"+name+"', mobile_number='"+mobile+"', email_id='"+email+"', age='"+age+"', gender='"+gender+"', maretial_status='"+maretial_status+"', height='"+height+"', weight='"+weight+"', bmi='"+bmi+"',  physical_activity='"+physical_activity+"', dietary_preferences='"+dietary_preferences+"', menstrual_cycle='"+menstrual_status+"', pregenancy_status='"+preganacy_status+"', menopausal_status='"+monopausal_status+"', chronic_disease='"+chronic_disease+"', sleep_pattern='"+sleep_pattern+"', date='"+date+"' where sr_no='"+sr_no+"'";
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
