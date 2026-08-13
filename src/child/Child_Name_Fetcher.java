/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package child;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author admin
 */
public class Child_Name_Fetcher
{
    public ArrayList getChildName(Statement st)
    {
        ArrayList child_name=new ArrayList();
        try
        {
            String query="select * from child_nutrition_info";
            ResultSet rs=st.executeQuery(query);
            while(rs.next())
            {
                child_name.add(rs.getString(2));
            }
            System.out.println("Child name: "+child_name);
        }
        catch(Exception ex)
        {
            System.out.println("Exception is: "+ex);
        }
        return child_name;
    }
}
