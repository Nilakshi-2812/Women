/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db_operation;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author admin
 */
public class women_nutrition_Data_Fetcher
{
    public ArrayList getNutrition_Data(Statement st,String sr_no)
    {
        ArrayList nutrition_details=new ArrayList();
        try
        {
            String query="select  * from women_nutrition_info where sr_no='"+sr_no+"'";
            ResultSet rs=st.executeQuery(query);
            if(rs.next())
            {
                nutrition_details.add(rs.getString(1));//srno
                nutrition_details.add(rs.getString(2));//name
                nutrition_details.add(rs.getString(3));//mobile
                nutrition_details.add(rs.getString(4));//email
                nutrition_details.add(rs.getString(5));//age
                nutrition_details.add(rs.getString(6));//gender
                nutrition_details.add(rs.getString(7));//maretial_status
                nutrition_details.add(rs.getString(8));//height
                nutrition_details.add(rs.getString(9));//weight
                nutrition_details.add(rs.getString(10));//bmi
                nutrition_details.add(rs.getString(11));//physical_activity
                nutrition_details.add(rs.getString(12));//dietary_preference
                nutrition_details.add(rs.getString(13));//menstrual_cycle
                nutrition_details.add(rs.getString(14));//pregenancy_status
                nutrition_details.add(rs.getString(15));//menopausal_status
                nutrition_details.add(rs.getString(16));//chronic_disease
                nutrition_details.add(rs.getString(17));//sleep_pattern
                nutrition_details.add(rs.getString(18));//date
            }
            System.out.println("Nutrition Details are: "+nutrition_details);
        }
        catch(Exception ex)
        {
            System.out.println("Exception is: "+ex);
        }
        return nutrition_details;
    }
}
