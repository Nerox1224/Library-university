
package Modelo.Clases;

import Modelo.ClasesAbstractas.LibroPlantilla;

public class LibroCopia extends LibroPlantilla{
    private final String estado;
    
    public LibroCopia(int Id, String Codigo, String Titulo, Editorial Editorial,String estado) {
        super(Id, Codigo, Titulo, Editorial);
        this.estado = estado;
    }

    public String getEstado() {
        return estado;
    }
    
    @Override
    public Object[] row(){
        return new Object[] {getId(),getCodigo(),getTitulo(),getEditorial().getNombre(),getEstado()};
    }
    
    @Override
    public String toString() {
        return getCodigo() + ":  " + getTitulo() + "  -  " + getEstado();
    }
}
