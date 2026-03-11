/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package modele;

/**
 *
 * @author HP 1030 G7
 */

import java.util.Scanner;
public class employe {
    
    public int mat;
    public String nom;
    public float sal;
    
    
    
    public employe()
    {
        
    }
    
    public employe(int m,String n,float s)
    {
        mat=m;
        nom=n;
        sal=s;
    }
   
    public void saisie()
    {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Saisir le matricule  :" );
        mat=sc.nextInt();
        
         System.out.println("Saisir le nom  :" );
         
         nom=sc.next();
         
          System.out.println("Saisir le s.base  :" );
          
          sal=sc.nextFloat();
        
        
    }
    
    
    
}
