package cl.duoc.ejemplo.repository;

import java.util.List;

import cl.duoc.ejemplo.Modelo.User;

import java.util.ArrayList;


public class UserRepository {
    private List<User> usuarios;
    public UserRepository(){
        usuarios = new ArrayList<>();

    usuarios.add(new User("Ana García", 25, "ana.garcia@email.com"));

    usuarios.add(new User("Carlos Ruiz", 32, "c.ruiz89@servidor.es"));

    usuarios.add(new User("Elena Beltrán", 19, "elena.b@webmail.org"));

    usuarios.add(new User("Marcos López", 45, "m.lopez.dev@gmail.com"));
        
    }
    public void guardar(User u){
        usuarios.add(u);
    }
    public List<User> mostrar(){
        return usuarios;
    }
    public User buscarUsuario(String correo){
        for(User usr :usuarios){
            if(usr.getCorreo().equalsIgnoreCase(correo)){
                return usr;
            }
        }
        return null;

    }
    public void borrarUsuario(User usr){
        usuarios.remove(usr);
    }

}
