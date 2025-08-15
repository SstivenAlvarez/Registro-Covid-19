/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author alvar
 */
public class conexion {
    
    public Connection con;
    public conexion(){
        EstablecerConexion(); 
        
    }
    public void EstablecerConexion(){
        String host= "localhost";
        String user= "root";
        String pass= "123";      
        String basededatos= "mydb";  
        try {
          Class.forName("com.mysql.jdbc.Driver");
          String newConnectionURL= "jdbc:mysql://"+host+"/"+basededatos+"?"+"user="+user+"&password="+pass+"&useSSL=false";
          con=DriverManager.getConnection(newConnectionURL);
          System.out.println("Conexion establecida");
        }
        catch(Exception e)
        {
          System.out.println("Error en la conexion 27 de noviembre");
        }
    }
    public void cerrarconexion(){
    try {
          con.close();
        }
        catch(Exception e)
        {
          System.out.println("Error en el cierre de la base de datos");
        }
    }
}


