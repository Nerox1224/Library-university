package Modelo.ClasesAbstractas;

import Modelo.ClasesInterfases.I_TableRow;

public abstract class Persona implements I_TableRow{
    private int Id;
    private final String DNI;
    private final String Nombre;
    private final String Apellido;
    private final String Correo;
    private final String Celular;

    public Persona(int Id, String DNI, String Nombre, String Apellido, String Correo, String Celular) {
        this.Id = Id;
        this.DNI = DNI;
        this.Nombre = Nombre;
        this.Apellido = Apellido;
        this.Correo = Correo;
        this.Celular = Celular;
    }

    public int getId() {
        return Id;
    }

    public String getDNI() {
        return DNI;
    }

    public String getNombre(){
        return Nombre;
    }
    
    public String getApellido(){
        return Apellido;
    }
    
    public String getNombre_(){
        return Nombre + " " + Apellido;
    }
    
    public String getCorreo() {
        return Correo;
    }

    public String getCelular() {
        return Celular;
    }
    
    public void setId(int id){
        this.Id = id;
    }
    
    @Override
    public abstract Object[] row();
}
