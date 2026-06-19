package Modelo.Clases;

import Modelo.ClasesAbstractas.LibroPlantilla;
import java.util.List;

public class Libro extends LibroPlantilla{
    private List<Autor> autores;
    private List<Genero> generos;

    public Libro(int Id, String Codigo, String Titulo, Editorial Editorial, List<Autor> autores, List<Genero> generos) {
        super(Id,Codigo,Titulo,Editorial);
        this.autores = autores;
        this.generos = generos;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }

    public void setGeneros(List<Genero> generos) {
        this.generos = generos;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public List<Genero> getGeneros() {
        return generos;
    }

    @Override
    public Object[] row() {
        return new Object[] {getId(),getCodigo(),getTitulo(),getEditorial().getNombre()};
    }
}
