package Modelo.Clases;

import Modelo.ClasesInterfases.I_TableRow;
import java.sql.Date;

public class Editorial implements I_TableRow{
    private int Id;
    private String Codigo;
    private String Nombre;
    private java.sql.Date FechaFundacion;

    public Editorial(int Id, String Codigo, String Nombre, java.sql.Date FechaFundacion) {
        this.Id = Id;
        this.Codigo = Codigo;
        this.Nombre = Nombre;
        this.FechaFundacion = FechaFundacion;
    }

    public void setId(int Id) {
        this.Id = Id;
    }

    public void setCodigo(String Codigo) {
        this.Codigo = Codigo;
    }

    public void setNombre(String Nombre) {
        this.Nombre = Nombre;
    }

    public void setFechaFundacion(Date FechaFundacion) {
        this.FechaFundacion = FechaFundacion;
    }

    public int getId() {
        return Id;
    }

    public String getCodigo() {
        return Codigo;
    }

    public String getNombre() {
        return Nombre;
    }

    public Date getFechaFundacion() {
        return FechaFundacion;
    }
    
    @Override
    public Object[] row(){
        return new Object[] {getId(),getCodigo(),getNombre(),getFechaFundacion()};
    }
    
    @Override
    public String toString() {
        return Nombre;
    }
}
