package Modelo.Clases;

import Modelo.ClasesAbstractas.Persona;

public class Usuario extends Persona{
    private final int idU;
    private final String Estado;
    private String PasswordHash;
    private final Rol Rol;
    
    public Usuario(int Id, String DNI, String Nombre, String Apellido, String Correo, String Celular,int idU, Rol rol,String estado,String PasswordHash) {
        super(Id, DNI, Nombre, Apellido, Correo, Celular);
        this.idU = idU;
        this.Estado = estado;
        this.PasswordHash = PasswordHash;
        this.Rol = rol;
    }
    
    public int getIdU(){
        return idU;
    }
    
    public String getEstado() {
        return Estado;
    }

    public String getPasswordHash() {
        return PasswordHash;
    }

    public Rol getRol() {
        return Rol;
    }
    
    public void setHash(String hash){
        this.PasswordHash = hash;
    }
    
    @Override
    public Object[] row(){
        return new Object[] {getIdU(),getId(),getDNI(),getNombre(),getCorreo(),getCelular(),getRol(),getEstado()};
    }
}
