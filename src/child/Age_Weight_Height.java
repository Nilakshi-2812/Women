/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package child;

import java.util.ArrayList;

/**
 *
 * @author admin
 */
public class Age_Weight_Height 
{
    public ArrayList getAge(ArrayList complete_data)
    {
        ArrayList <Double>age_data=new <Double>ArrayList();
        for (int i = 0; i < complete_data.size(); i++) 
        {
            ArrayList row=(ArrayList)complete_data.get(i);
            double age=(double)row.get(0);
           // double age1=Double.parseDouble(age);
            age_data.add(age);
        }
        System.out.println("Age: "+age_data);
        return age_data;
    }
     public ArrayList getWeight(ArrayList complete_data)
    {
        ArrayList <Double>weight_data=new <Double>ArrayList();
        for (int i = 0; i < complete_data.size(); i++) 
        {
            ArrayList row=(ArrayList)complete_data.get(i);
            double weight=(double)row.get(2);
           // double weight1=Double.parseDouble(weight);
            weight_data.add(weight);
        }
        System.out.println("Weight: "+weight_data);
        return weight_data;
    }
     public ArrayList getHeight(ArrayList complete_data)
    {
        ArrayList <Double>height_data=new <Double>ArrayList();
        for (int i = 0; i < complete_data.size(); i++) 
        {
            ArrayList row=(ArrayList)complete_data.get(i);
            double weight=(double)row.get(4);
           // double weight1=Double.parseDouble(weight);
            height_data.add(weight);
        }
        System.out.println("Height: "+height_data);
        return height_data;
    }
}
