/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BBDD;

import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author esaac
 */
public class FachadaBBDD {
    
    DAOCliente f = new DAOCliente();
    
    public void altaCliente(Cliente c) throws SQLException{
    
    f.altaCliente(c);
    
    
    }
    
    public ArrayList<Cliente> getall() throws SQLException{
    
    return f.getall();
    
    
    }
    
    public ArrayList<Cliente> getOne(String dni) throws SQLException{
    
    return f.getOne(dni);
    
    
    }
    
}
