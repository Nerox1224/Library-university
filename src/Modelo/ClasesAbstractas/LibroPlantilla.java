
package Modelo.ClasesAbstractas;

import Modelo.Clases.Editorial;
import Modelo.ClasesInterfases.I_TableRow;

public abstract class LibroPlantilla implements I_TableRow{
    private int Id;
    private String Codigo;
    private String Titulo;
    private Editorial Editorial;

    public LibroPlantilla(int Id, String Codigo, String Titulo, Editorial Editorial) {
        this.Id = Id;
        this.Codigo = Codigo;
        this.Titulo = Titulo;
        this.Editorial = Editorial;
    }

    public int getId() {
        return Id;
    }

    public String getCodigo() {
        return Codigo;
    }

    public String getTitulo() {
        return Titulo;
    }

    public Editorial getEditorial() {
        return Editorial;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public void setCodigo(String Codigo) {
        this.Codigo = Codigo;
    }

    public void setTitulo(String Titulo) {
        this.Titulo = Titulo;
    }

    public void setEditorial(Editorial Editorial) {
        this.Editorial = Editorial;
    }
    
    @Override
    public abstract Object[] row();
    
}
