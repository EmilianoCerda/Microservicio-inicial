package cl.duoc.ejemplo.Control;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.ejemplo.Modelo.User;
import cl.duoc.ejemplo.repository.UserRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;




@RestController
@RequestMapping("/usuarios")
public class UserController {

    private UserRepository datos;

    public UserController(){
        datos = new UserRepository();
    }
    

    @GetMapping("")
    public String test(){
        return "hola mundo";
    }
    // LocalHost:8081/usuarios/mostrarTodo -> mostrar Usuarios
    @GetMapping("/mostrarTodo")
    public List<User> mostrarTodo(){
        return datos.mostrar();
    }
    // LocalHost:8081/usuarios/guardar -> guardar un usuario
    @PostMapping("/guardar")
    public User guardarUsuario(@RequestBody User usr){
        datos.guardar(usr);
        return usr;
    }
    @GetMapping("/usuario")
    public User obtenerUsuario(@RequestParam("correo") String correo) {
        return datos.buscarUsuario(correo);
    }
    @DeleteMapping("/usuario")
    public void borrarUsuario(@RequestParam("correo")String correo){
        User usr = datos.buscarUsuario(correo);
        if (usr != null){
            datos.borrarUsuario(usr);
        }
    } 
    


}
