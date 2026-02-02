package pe.com.service;

import pe.com.model.Cuenta;
import pe.com.model.Usuario;

import java.util.List;

public class AuthService {

    private List<Usuario> usuarios;
 //   private List<Cuenta> cuentas;

    private Cuenta cuentas;
    public AuthService(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }


    public Usuario login(String email, String password){

        Usuario usuario = buscarPorEmail(email);


        if(usuario == null){
            return null; //usuario no existe
        }

        if (usuario.isBloqueado()){
            return null; //usuario bloqueado
        }




        if (!usuario.getPassword().equals(password)){
            usuario.setIntentosFallidos(usuario.getIntentosFallidos() +1);

            if (usuario.getIntentosFallidos() >=3){
                usuario.setBloqueado(true);
            }

            return null;
        }


        //login exitoso
        usuario.setIntentosFallidos(0);
        return usuario;


    }




    private Usuario buscarPorEmail(String email){

        for (Usuario u:usuarios){
            if(u.getEmail().equals(email)){
                return u;
            }
        }
        return null;
    }




}
