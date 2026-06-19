package Controlador;

import Servicios.MoraService;
import java.math.BigDecimal;

public class MoraController {
    private final MoraService service = new MoraService();
    public Object[] loadMora(){
        return service.loadMora();
    }
    
    public Object update(String price){
        if (price.isBlank()) return "Completa el campo de valor de mora.";
        try{
            BigDecimal value = new BigDecimal(price);
            if(value.compareTo(BigDecimal.ZERO) < 0){
                return "El valor de la mora debe ser como mínimo 0.";
            }
            return service.update(value);
        }
        catch(Exception e){
            return "Formato del nuevo precio inválido";
        }
    }
}
