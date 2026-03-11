package cl.duoc.ejemplo.Modelo;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private String nombre;
    private int edad;
    private String correo;

}
