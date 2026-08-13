/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package db_operation;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author welcome
 */
public class Serial_Number_Fetcher
{
     public ArrayList getWomenSerialID(Statement st)
    {
        ArrayList a1=new ArrayList();
        
        try
        {
              
            String query="select * from women_nutrition_info";
             ResultSet rs=st.executeQuery(query);
             while(rs.next())
             {
                 a1.add(rs.getString(1));
             }
           
        }
        catch(Exception ex)
        {
            System.out.println("Exception is: "+ex);
        }
        System.out.println("A1 is: "+a1);
        return a1;
    }
     
      public ArrayList getChildSerialID(Statement st)
    {
        ArrayList a1=new ArrayList();
        
        try
        {
              
            String query="select * from child_nutrition_info";
             ResultSet rs=st.executeQuery(query);
             while(rs.next())
             {
                 a1.add(rs.getString(1));
             }
           
        }
        catch(Exception ex)
        {
            System.out.println("Exception is: "+ex);
        }
        System.out.println("A1 is: "+a1);
        return a1;
    }
}
