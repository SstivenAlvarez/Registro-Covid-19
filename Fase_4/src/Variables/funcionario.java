/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Variables;

import java.sql.PreparedStatement;
import Conexion.conexion;
import java.sql.SQLException;

public class funcionario extends Usuario {

    public funcionario(String Id, String Nombres, String Edad, String Telefono, String Jornada, String Cargo) {
        super(Id, Nombres, Edad, Telefono);
        this.Jornada=Jornada;
        this.Cargo=Cargo;
    }
    public String Jornada;
    public String getJornada(){
     return Jornada;
    }
    public void setJornada(String Jornada)
    {
            this.Jornada = Jornada;
    }
    
    public String Cargo;
    public String getCargo(){
     return Cargo;
    }
    public void setCargo(String Cargo)
    {
            this.Cargo = Cargo;
    }
    private static conexion conex=new conexion();

    public void insertarFuncionario() throws SQLException{
        System.out.println(Id);
        System.out.println(Nombres);
        System.out.println(Edad);
        System.out.println(Telefono);
        System.out.println(Cargo);
        System.out.println(Jornada);
      String seleccion="INSERT INTO `funcionario` (`IdFuncionario`, `Nombres`, `Edad`, `Telefono`,`Cargo`, `Jornada`)"+"VALUES(?,?,?,?,?,?)";  
      PreparedStatement ps=conex.con.prepareStatement(seleccion);
      ps.setString(1, Id);
      ps.setString(2, Nombres);
      ps.setString(3, Edad);
      ps.setString(4, Telefono);
      ps.setString(5, Cargo);
      ps.setString(6, Jornada);
      ps.executeUpdate();
    }

    public void crear_Funcionario() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    } 
}
