package Modelo.Clases;

import Modelo.ClasesInterfases.I_TableRow;

public class Autor implements I_TableRow{
    private int id;
    private final String Nombre;
    private final java.sql.Date Fecha;

    public Autor(int id, String Nombre, java.sql.Date Fecha) {
        this.id = id;
        this.Nombre = Nombre;
        this.Fecha = Fecha;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    
    public int getId() {
        return id;
    }

    public String getNombre() {
        return Nombre;
    }

    public java.sql.Date getFecha() {
        return Fecha;
    }
    
    @Override
    public Object[] row(){
        Object[] row = {getId(),getNombre(),getFecha()};
        return row;
    }
    
    @Override
    public String toString() {
        return Nombre;
    }
}
