/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package child;



import women_nutrition.*;
import db_operation.Serial_Number_Fetcher;
import java.sql.Statement;
import java.util.ArrayList;


/**
 *
 * @author welcome
 */
public class Serial_Number_Child 
{
     public String getSerialNumber(Statement st)
    {
         
       int sid=0;
        ArrayList serialNum=new Serial_Number_Fetcher().getChildSerialID(st);
        System.out.println("Serial Number is:"+serialNum);
        
        if (serialNum.size()==0)
        {
            sid=1;
        }
        else
        {
            String big=(String)serialNum.get(0);
            
            
            int bg=Integer.parseInt(big);
            
            for (int i = 0; i < serialNum.size(); i++) 
            {
                String si=(String)serialNum.get(i);
             
                 int s=Integer.parseInt(si);
                
                
                if(s>=bg)
                {
                    bg=s;
                }
          
            }
               sid=bg+1;
              
        }
        String srno=Integer.toString(sid);
        System.out.println("Biggest Serial Number is: "+sid);
        return srno;
    }
}
