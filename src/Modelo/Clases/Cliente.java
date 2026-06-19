package Modelo.Clases;

import Modelo.ClasesAbstractas.Persona;

public class Cliente extends Persona{
    private int idC;
    private String Acceso;

    public Cliente(String Acceso,int idC, int Id, String DNI, String Nombre, String Apellido, String Correo, String Celular) {
        super(Id, DNI, Nombre, Apellido, Correo, Celular);
        this.Acceso = Acceso;
        this.idC = idC;
    }

    public int getIdC() {
        return idC;
    }

    public void setIdC(int idC) {
        this.idC = idC;
    }

    public String getAcceso() {
        return Acceso;
    }
    
    public void setAcceso(String Acceso){
        this.Acceso = Acceso;
    }
    
    @Override
    public Object[] row(){
        return new Object[] {getIdC(),getId(),getDNI(),getNombre_(),getCorreo(),getCelular(),getAcceso()};
    }
    
    @Override
    public String toString() {
        return getDNI() + ": " +getNombre();
    }
}
