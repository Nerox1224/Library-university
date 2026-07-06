package Servicios;

import ConnectionSql.MoraDAO;
import java.math.BigDecimal;

public class MoraService {
    private final MoraDAO moraDAO = new MoraDAO();
            
    public Object[] loadMora(){
        return moraDAO.loadMora();
    }
    
    public boolean update(BigDecimal price){
        return moraDAO.update(price);
    }
}
