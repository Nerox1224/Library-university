package Controlador;

import Modelo.Clases.Usuario;
import Principal.UserLogin;
import Servicios.HelpClases.PasswordHash;
import Servicios.LoginService;
import UI.Login;
import UI.UserVar;
import javax.swing.JFrame;

public class ControllerLogin {
    private final LoginService service = new LoginService();
    
    public Object validate(String login,char[] Password){
        if (login.isBlank() || Password.length == 0){
            return "Completa todos los campos ";
        }
        try{ int p = Integer.parseInt(login);}
        catch(Exception e){return "DNI con formato inválido.";}
        
        String password = new String(Password);
        try{
            Usuario u  = service.validate(login, PasswordHash.sha256(password));
            if(u != null){
                UserLogin.user = u;
                UserVar uv = new UserVar(this);
                uv.setVisible(true);
                return true;
            }
            return "DNI o contraseña invalidas.";
        }
        finally{
            java.util.Arrays.fill(Password, '0');
            password = "";
        }
    }
    
    public void closeSession(JFrame fm){
        Login l = new Login();
        l.setVisible(true);
        UserLogin.user = null;
        fm.dispose();
    }
}
