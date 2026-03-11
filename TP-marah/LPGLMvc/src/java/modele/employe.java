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
public class employe {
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
    
    
    
    public employe()
    {
        
    }
    
    
    public employe(int m,String n,float s)
    {
        mat=m;
        no=n;
        sal=s;
    }
    
    
    
    
    
    
}
