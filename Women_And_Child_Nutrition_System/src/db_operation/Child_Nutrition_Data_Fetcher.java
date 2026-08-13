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
public class Child_Nutrition_Data_Fetcher 
{
    public ArrayList getData(Statement st, String sr_no)
    {
        ArrayList nutrition_details=new ArrayList();
        try
        {
            String query="select  * from child_nutrition_info where sr_no='"+sr_no+"'";
            ResultSet rs=st.executeQuery(query);
            if(rs.next())
            {
                nutrition_details.add(rs.getString(1));//srno
                nutrition_details.add(rs.getString(2));//childname
                nutrition_details.add(rs.getString(3));//parentname
                nutrition_details.add(rs.getString(4));//mobile
                nutrition_details.add(rs.getString(5));//email
                nutrition_details.add(rs.getString(6));//age
                nutrition_details.add(rs.getString(7));//gender
                nutrition_details.add(rs.getString(8));//height
                nutrition_details.add(rs.getString(9));//weight
                nutrition_details.add(rs.getString(10));//bmi
                nutrition_details.add(rs.getString(11));//date
                nutrition_details.add(rs.getString(12));//inj1
                nutrition_details.add(rs.getString(13));//inj2
                nutrition_details.add(rs.getString(14));//inj3
                nutrition_details.add(rs.getString(15));//inj4
                nutrition_details.add(rs.getString(16));//inj5
                nutrition_details.add(rs.getString(17));//inj6
                nutrition_details.add(rs.getString(18));//inj7
                nutrition_details.add(rs.getString(19));//inj8
                nutrition_details.add(rs.getString(20));//inj9
                nutrition_details.add(rs.getString(21));//inj10
                nutrition_details.add(rs.getString(22));//inj11
                nutrition_details.add(rs.getString(23));//inj12
                nutrition_details.add(rs.getString(24));//inj13
                nutrition_details.add(rs.getString(25));//inj14
                nutrition_details.add(rs.getString(26));//inj15
                nutrition_details.add(rs.getString(27));//inj16
                nutrition_details.add(rs.getString(28));//inj17
                    
            }
            System.out.println("Nutrition Details are: "+nutrition_details);
        }
        catch(Exception ex)
        {
            System.out.println("Exception is :"+ex);
        }
        return nutrition_details;
    }
}
