/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Variables;


public class Usuario {
    public String Id;
    public String Nombres;
    public String Edad;
    public String Telefono;


    public String getId() {
        return Id;
    }
    public void setId(String Id) {
        this.Id = Id;
    }


    public String getNombres() {
        return Nombres;
    }
    public void setNombres(String Nombres) {
        this.Nombres = Nombres;
    }


    public String getEdad() {
        return Edad;
    }
    public void setEdad(String Edad) {
        this.Edad = Edad;
    }


    public String getTelefono() {
        return Telefono;
    }
    public void setTelefono(String Telefono) {
        this.Telefono = Telefono;
    }

    public Usuario(String Id, String Nombres, String Edad, String Telefono) {
        this.Id = Id;
        this.Nombres = Nombres;
        this.Edad = Edad;
        this.Telefono = Telefono;
    }
    
}
