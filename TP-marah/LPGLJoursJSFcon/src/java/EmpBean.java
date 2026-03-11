/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import javax.inject.Named;
import javax.enterprise.context.ApplicationScoped;

/**
 *
 * @author HP 1030 G7
 */
@Named(value = "empBean")
@ApplicationScoped
public class EmpBean {

    /**
     * Creates a new instance of EmpBean
     */
    
    private int mat;
    private String no;
    private float sal;

    public int getMat() {
        return mat;
    }

    public void setMat(int mat) {
        this.mat = mat;
    }

    public String getNo() {
        return no;
    }

    public void setNo(String no) {
        this.no = no;
    }

    public float getSal() {
        return sal;
    }

    public void setSal(float sal) {
        this.sal = sal;
    }
    
    
    public EmpBean() {
    }
    
    public void ajout()
    {
        modele.employe emp=new modele.employe();
        emp.setMat(mat);
        emp.setSal(sal);
        emp.setNo(no);
        
          try
            {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con=null;
                con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","lpgl","marah");
                Statement s1 = con.createStatement();
                String req="insert into employe values("+emp.getMat()+",'"+emp.getNo()+"',"+emp.getSal()+")";
                int res=s1.executeUpdate(req);
            }
          catch(ClassNotFoundException e)
          {
              System.out.println("err pilote");
          }
          catch(SQLException d)
          {
              System.out.println("err de connexion");
          }
          
    }
}
