package Servicios;

import ConnctionSql.LoginDAO;
import Modelo.Clases.Usuario;

public class LoginService {
    private final LoginDAO loginDAO = new LoginDAO();
    public Usuario validate(String dni,String hash){
        return loginDAO.validate(dni, hash);
    }
}
