package cl.duoc.ejemplo.repository;

import java.util.List;

import cl.duoc.ejemplo.Modelo.User;

import java.util.ArrayList;


public class UserRepository {
    private List<User> usuarios;
    public UserRepository(){
        usuarios = new ArrayList<>();
        
    }
    public void guardar(User u){
        usuarios.add(u);
    }
    public List<User> mostrar(){
        return usuarios;
    }

}
