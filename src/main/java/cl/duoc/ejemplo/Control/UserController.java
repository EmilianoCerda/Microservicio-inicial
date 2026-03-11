package cl.duoc.ejemplo.Control;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.duoc.ejemplo.Modelo.User;
import cl.duoc.ejemplo.repository.UserRepository;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/usuarios")
public class UserController {

   

    public UserController(){
        datos = new UserRepository();
    }
     @Autowired
    private UserRepository datos;


    @GetMapping("")
    public String test(){
        return "hola mundo";
    }
    @GetMapping("/mostrarTodo")
    public List<User> mostrarTodo(){
        return datos.mostrar();
    }


}
