package co.edu.sena.usuarios.servicio;

import co.edu.sena.usuarios.modelo.Usuario;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

/**
 * Componente de Servicio encargado de gestionar la logica de negocio de usuarios.
 * La anotacion @Service le indica al Framework Spring Boot que administre este objeto.
 */
@Service
public class UsuarioService {

    // Lista estatica simulada en memoria volatil para pruebas del modulo
    private static final List<Usuario> LISTA_USUARIOS = new ArrayList<>();

    // Inicializacion automatica del modulo con un registro semilla
    static {
        LISTA_USUARIOS.add(new Usuario("Instructor Base SENA", "instructor@sena.edu.co", "Administrador"));
    }

    /**
     * Recupera la coleccion completa de usuarios registrados.
     * 
     * @return Lista con todas las entidades existentes.
     */
    public List<Usuario> listarTodosLosUsuarios() {
        return LISTA_USUARIOS;
    }

    /**
     * Procesa los datos y almacena un nuevo usuario asignandole un ID secuencial unico.
     * 
     * @param usuario Instancia del modelo cargado desde la vista.
     */
    public void registrarNuevoUsuario(Usuario usuario) {
        usuario.setId(LISTA_USUARIOS.size() + 1);
        LISTA_USUARIOS.add(usuario);
    }
}
