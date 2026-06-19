package Modelo.Clases;

import Modelo.ClasesInterfases.I_TableRow;

public class Genero implements I_TableRow{
    private int Id;
    private String Genero;

    public Genero(int Id, String Genero) {
        this.Id = Id;
        this.Genero = Genero;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public void setGenero(String Genero) {
        this.Genero = Genero;
    }

    public int getId() {
        return Id;
    }

    public String getGenero() {
        return Genero;
    }
    
    @Override
    public Object[] row(){
        return new Object[] {getId(),getGenero()};
    }
    
    @Override
    public String toString() {
        return Genero;
    }
}
