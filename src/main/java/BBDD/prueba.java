/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package BBDD;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author esaac
 */
public class prueba {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
        try {
            FachadaBBDD f = new FachadaBBDD();
//            Cliente aa = new Cliente("87654321Z", "Pepe", "Gonzales");
//            f.altaCliente(aa);
            for(Cliente c: f.getOne("87654321Z")){
            
                System.out.println(c.toString());
            
            }
        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
        
    }
    
}
