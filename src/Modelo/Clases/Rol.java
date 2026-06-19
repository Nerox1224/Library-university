package Modelo.Clases;

import Modelo.ClasesInterfases.I_TableRow;

public class Rol implements I_TableRow{
    private int Id;
    private final String rol;
    private final int nivelAutoridad;

    public Rol(int Id, String rol, int nivelAutoridad) {
        this.Id = Id;
        this.rol = rol;
        this.nivelAutoridad = nivelAutoridad;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public int getId() {
        return Id;
    }

    public String getRol() {
        return rol;
    }

    public int getNivelAutoridad() {
        return nivelAutoridad;
    }
    
    @Override
    public Object[] row(){
        return new Object[] {getId(),getRol(), getNivelAutoridad()};
    }
    
    @Override
    public String toString() {
        return rol;
    }
}
