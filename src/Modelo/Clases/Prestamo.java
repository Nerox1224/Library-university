
package Modelo.Clases;

import Modelo.ClasesInterfases.I_TableRow;
import java.math.BigDecimal;
import java.sql.Date;

public class Prestamo implements I_TableRow{
    
    private final int id;
    private final int idCliente;
    private final java.sql.Date fechaPrestamo;
    private final java.sql.Date fechaLimite;
    private final java.sql.Date fechaDevuelto;
    private final BigDecimal mora;
    private final String estadoMora;
    private final String DNI;
    private final String cliente;

    public Prestamo(int id,int idCliente, Date fechaPrestamo, Date fechaLimite, Date fechaDevuelto, BigDecimal mora, String estadoMora, String DNI, String cliente) {
        this.id = id;
        this.idCliente = idCliente;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaLimite = fechaLimite;
        this.fechaDevuelto = fechaDevuelto;
        this.mora = mora;
        this.estadoMora = estadoMora;
        this.DNI = DNI;
        this.cliente = cliente;
    }

    public int getId() {
        return id;
    }

    public int getIdCliente(){
        return idCliente;
    }
    
    public java.sql.Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    public java.sql.Date getFechaLimite() {
        return fechaLimite;
    }

    public java.sql.Date getFechaDevuelto() {
        return fechaDevuelto;
    }

    public BigDecimal getMora() {
        return mora;
    }

    public String getEstadoMora() {
        return estadoMora;
    }

    public String getDNI() {
        return DNI;
    }

    public String getCliente() {
        return cliente;
    }
    
    @Override
    public Object[] row() {
        return new Object[] {getId(),getIdCliente(),getDNI(),getCliente(),getFechaPrestamo(),getFechaLimite(),getFechaDevuelto(),getMora(),getEstadoMora()};
    }
}
