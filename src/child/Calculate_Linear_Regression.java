/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package child;

import java.text.DecimalFormat;
import java.util.ArrayList;

/**
 *
 * @author welcome
 */
public class Calculate_Linear_Regression 
{
    public double getLinearRegressionFactor(ArrayList a,ArrayList c,double s)
    {
        double b=0.0;
        double x=0.0;
        double y=0.0;
         double sumX=0.0,sumXY=0.0,sumX2=0.0,m=0.0;
        double sumY=0.0;
        int n=a.size();
        for (int i = 0; i < a.size(); i++) 
        {
            double val_x=(double)a.get(i);
            double val_y=(double)c.get(i);
//            x=(double)a.get(i);
//            y=(int)c.get(i);
//            x=Double.parseDouble(val_x);
//            y=Double.parseDouble(val_y);
            System.out.println("x is: "+val_x+" Y is: "+val_y);
            double x2=val_x*val_x;
            double xy=(double)val_x*val_y;
            
            sumX=sumX+val_x;
            
            double sumX_sq=sumX*sumX;
            sumY=sumY+val_y;
            
            sumX2=sumX2+x2;
            
            sumXY=sumXY+xy;
//            System.out.println("x2 is: "+x2+" xy is: "+xy+" sumx is="+sumX+" sumy is:"+sumY+" sumx2 is: "+sumX2+" sumxy is:"+sumXY);
             double m1=(double)((n*sumXY)-(sumX*sumY));
            double m2=(double)(n*(sumX2)-(sumX_sq));
//            System.out.println("m1 is: "+m1+" m2 is: "+m2);
            m=m1/m2;
//            System.out.println("m is: "+m);
            m=Double.parseDouble(new DecimalFormat("##.##").format(m));
            System.out.println("M  is: "+m);
            b=(sumY-(m*sumX))/n;
            b=Double.parseDouble(new DecimalFormat("##.##").format(b));
            System.out.println(" b is: "+b);
        }
        
       y=(double)m*s+b;
       y=Double.parseDouble(new DecimalFormat("##.##").format(y));
        System.out.println("y Is"+y);
        return y;
    }
}
