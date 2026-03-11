

import java.util.*;
public class prog {
    
    public static void main(String [] arg)
    {
        float cum=0;
     ArrayList tab = new ArrayList();
     
     for (int i=0;i<3;i++)
     {
     modele.employe emp = new modele.employe();
     
     emp.saisie();
     tab.add(emp);
     }
     
     
     //liste
     
     Iterator<modele.employe> it=tab.iterator();
     while(it.hasNext())
     {
         modele.employe val = it.next();
         
         System.out.println("Matricule est : "+val.mat);
          System.out.println("Nom est : "+val.nom);
           System.out.println("Salaire est : "+val.sal);
          System.out.println("");
          
          cum=cum+val.sal;
     }
      System.out.println("Salaire global  est : "+cum);
         
         
         
         
         
         
         
         
     
     
        
    }
    
}
