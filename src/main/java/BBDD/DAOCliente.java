/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BBDD;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author esaac
 */
public class DAOCliente {
    
    
    public void altaCliente(Cliente c) throws SQLException{
    
    Conexion cn = new Conexion();
    String sql = "INSERT INTO clientes (dni, nombre, apellido) VALUES (?, ?, ?)";
    PreparedStatement ps = cn.getConn().prepareStatement(sql);
    ps.setString(1, c.getDni());
    ps.setString(2, c.getNombre());
    ps.setString(3, c.getApellido());
    ps.executeUpdate();
    
    }
    
    public ArrayList<Cliente> getall() throws SQLException{
    
    ArrayList<Cliente> listaClientes = new ArrayList();
    Conexion conector = new Conexion();
        Statement stmt = conector.getConn().createStatement();
        String sql = "SELECT * FROM clientes";
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
          listaClientes.add(new Cliente(rs.getString("dni"),rs.getString("nombre"), rs.getString("apellido")));
        }
        rs.close();
        stmt.close();
        conector.getConn().close();
        return listaClientes;

    }
    
    public ArrayList<Cliente> getOne(String dni) throws SQLException{
    
    ArrayList<Cliente> listaClientes = new ArrayList();
    Conexion conector = new Conexion();
        Statement stmt = conector.getConn().createStatement();
        String sql = "SELECT * FROM clientes where dni='" + dni + "'";
        ResultSet rs = stmt.executeQuery(sql);
        while (rs.next()) {
          listaClientes.add(new Cliente(rs.getString("dni"),rs.getString("nombre"), rs.getString("apellido")));
        }
        rs.close();
        stmt.close();
        conector.getConn().close();
        return listaClientes;

    }
    
}
