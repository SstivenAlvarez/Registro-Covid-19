

package Variables;

import Conexion.conexion;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class paciente extends Usuario {
    

    public paciente(String Id, String Nombres, String Edad, String Telefono, String TipoDeVacuna, String FechaPrimeraDosis, String FechaSegundaDosis, String Grupo) {
        super(Id, Nombres, Edad, Telefono);
        this.TipoDeVacuna=TipoDeVacuna;
        this.FechaPrimeraDosis=FechaPrimeraDosis;
        this.FechaSegundaDosis=FechaSegundaDosis;
        this.Grupo=Grupo;
    }
    
    public String TipoDeVacuna;
    public String getTipoDeVacuna(){
     return TipoDeVacuna;
    }
    public void setTipoDeVacuna(String TipoDeVacuna)
    {
            this.TipoDeVacuna = TipoDeVacuna;
    }
    
    
    public String FechaPrimeraDosis;
    public String getFechaPrimeraDosis(){
     return FechaPrimeraDosis;
    }
    public void setFechaPrimeraDosis(String FechaPrimeraDosis)
    {
            this.FechaPrimeraDosis = FechaPrimeraDosis;
    }
    
    public String FechaSegundaDosis;
    public String getFechaSegundaDosis(){
     return FechaPrimeraDosis;
    }
    public void setFechaSegundaDosis(String FechaSegundaDosis)
    {
            this.FechaSegundaDosis = FechaSegundaDosis;
    }
    
    public String Grupo;
    public String getGrupo(){
     return Grupo;
    }
    public void setGrupo(String Grupo)
    {
            this.Grupo = Grupo;
    }
    private static conexion conex=new conexion();
      
    
    public void insertarPaciente() throws SQLException{
        System.out.println(Id);
        System.out.println(Nombres);
        System.out.println(Edad);
        System.out.println(Telefono);
        System.out.println(TipoDeVacuna);
        System.out.println(FechaPrimeraDosis);
        System.out.println(FechaSegundaDosis);
        System.out.println(Grupo);
        String seleccion= "INSERT INTO `paciente` (`IdPaciente`, `Nombres`, `Edad`, `Telefono`, `TipoDeVacuna`, `FechaPrimeraDosis`, `FechaSegundaDosis`, `Grupo`)"+" VALUES(?,?,?,?,?,?,?,?)";
        PreparedStatement ps=conex.con.prepareStatement(seleccion);
      ps.setString(1, Id);
      ps.setString(2, Nombres);
      ps.setString(3, Edad);
      ps.setString(4, Telefono);
      ps.setString(5, TipoDeVacuna);
      ps.setString(6, FechaPrimeraDosis);
      ps.setString(7, FechaSegundaDosis);
      ps.setString(8, Grupo);
      ps.executeUpdate();
    }

    public void crear_Paciente() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    } 
    
    
}    
