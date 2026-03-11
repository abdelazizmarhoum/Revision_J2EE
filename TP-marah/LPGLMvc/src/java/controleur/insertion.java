/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controleur;

/**
 *
 * @author HP 1030 G7
 */

import java.sql.*;
public class insertion {
    
    public static void ajout(modele.employe ob)
    {
        connexion.connexion.getConnection();
        try
        {
        PreparedStatement s1 = connexion.connexion.con.prepareStatement("insert into employe values(?,?,?)");
        s1.setInt(1,ob.getMat());
        s1.setString(2,ob.getNo());
        s1.setFloat(3,ob.getSal());
        
        ResultSet res=s1.executeQuery();
        
        
        }
        catch(SQLException ee)
        {
            System.out.println("err de connexion");
        }
        
    }
    
}
