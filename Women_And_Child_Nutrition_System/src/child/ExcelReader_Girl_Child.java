/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package child;


import java.io.*;
import java.util.ArrayList;
import jxl.Cell;
import jxl.Sheet;
import jxl.Workbook;
 /* Import declarations to the JExcel JAR file *//* Import declarations to the JExcel JAR file */
public class ExcelReader_Girl_Child /* The name of our class file */
{

    public ArrayList getExcelData(String sf)
    {
//        System.out.println(sf);
        ArrayList mas=new ArrayList();

      try
        {
            Workbook ReadExcel = Workbook.getWorkbook(new File(sf));
            Sheet sheet = ReadExcel.getSheet(0);
            int a=sheet.getColumns();
            int b=sheet.getRows();
//            System.out.println("Number of collumns "+Integer.toString(a));
//            System.out.println("Number of rows " +Integer.toString(b));
           
            for (int i=1;i<b;i++)
            {
                ArrayList <Double>row=new <Double>ArrayList();
                for(int j=0;j<a;j++)
                {

//                    System.out.println("a is "+a);

                Cell a1 = sheet.getCell(j,i); /* Get the first cell of Column A , 0 maps to A */

                String ed = a1.getContents();
                ed=ed.trim();
                ed=ed.toLowerCase();
                double ed1=Double.parseDouble(ed);

//                System.out.print(ed+" ");
                   // if(!ed.isEmpty())
                row.add(ed1);
//                    System.out.println("row is: "+row);
                }
                mas.add(row);
                //System.out.println("");
            }
              ReadExcel.close();
              System.out.println("master: "+mas);
            }
        catch (Exception i)
        {
            System.out.println("Exception is "+i);
        }

        return mas;
        
    }
}