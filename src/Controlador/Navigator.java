package Controlador;

import UI.Auditorias.AuditoriaPanel;
import UI.Clientes.Clientes;
import UI.Libros.AutorPanel;
import UI.Libros.EditorialPanel;
import UI.Libros.GeneroPanel;
import UI.Libros.LibroPanel;
import UI.Prestamos.PrestamosPanel;
import UI.Prestamos.PrestarLibroPanel;
import UI.Usuarios.RolUser;
import UI.Usuarios.UsuarioPanel;
import UI.ViewPincipal;
import java.awt.CardLayout;
import javax.swing.JPanel;

public class Navigator {
    //todos los roles
    private final ViewPincipal principal = new ViewPincipal();
    private LibroPanel libro;
    private AutorPanel autor;
    private GeneroPanel genero;
    private EditorialPanel editorial;
    private Clientes cliente;
    private PrestarLibroPanel prestar;
    private PrestamosPanel prestamos;
    private AuditoriaPanel auditoria;
    private UsuarioPanel usuario;
    private RolUser rol;
    
    private final CardLayout card;
    private final JPanel container;

    public Navigator(JPanel container,CardLayout card) {
        this.card = card;
        this.container = container;
        container.add(principal);
    }
    
    public void loadPanelAdmin(int nivelDeAutoridad){
        if(nivelDeAutoridad  == 8){
            auditoria = new AuditoriaPanel();
            container.add(auditoria,"Auditoria");
            return;
            
        }
        if(nivelDeAutoridad >= 4){
            libro = new LibroPanel();
            autor = new AutorPanel();
            genero = new GeneroPanel();
            editorial = new EditorialPanel();
            cliente = new Clientes();
            prestar = new PrestarLibroPanel();
            prestamos = new PrestamosPanel();
            
            container.add(libro,"Libro");
            container.add(autor,"Autor");
            container.add(genero,"Genero");
            container.add(editorial,"Editorial");
            container.add(cliente, "Cliente");
            container.add(prestar,"Prestar");
            container.add(prestamos,"Prestamos");
        }
        if(nivelDeAutoridad >= 6){
            libro.showNoAcces();
            autor.showNoAcces();
            genero.showNoAcces();
            editorial.showNoAcces();
        }
        //solo admin
        if(nivelDeAutoridad >= 10){
            usuario = new UsuarioPanel();
            rol = new RolUser();
            auditoria = new AuditoriaPanel();
            container.add(auditoria,"Auditoria");
            container.add(usuario,"Usuario");
            container.add(rol,"Rol");
        }
    } 
    
    public void show(String nombre){
        switch (nombre) {
            case "Libro" -> libro.LoadData();
            case "Autor" -> autor.loadData();
            case "Genero" -> genero.loadData();
            case "Editorial" -> editorial.loadData();
            case "Usuario" -> usuario.loadData();
            case "Cliente" -> cliente.loadData();
            case "Prestar" -> prestar.loadData();
            case "Prestamos" -> prestamos.loadData();
            default -> System.out.println("Vista principal");
        }
        card.show(container, nombre);
    }
}
