package co.edu.sena.usuarios.controlador;

import co.edu.sena.usuarios.modelo.Usuario;
import co.edu.sena.usuarios.servicio.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * Controlador de Spring Boot encargado de interceptar y gestionar las peticiones
 * HTTP (GET y POST) referentes al modulo de Gestion de Usuarios.
 * 
 * La anotacion @Controller le indica al Framework que esta clase actua bajo el
 * patron Arquitectonico Modelo-Vista-Controlador.
 * 
 * @author Jhoan Sebastian Suarez Castaño
 */
@Controller
public class UsuarioController {

    // Inyeccion automatica del servicio de negocio
    private final UsuarioService usuarioService;

    /**
     * Constructor del controlador que inicializa el servicio inyectado.
     * 
     * @param usuarioService Instancia administrada de la logica empresarial.
     */
    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    /**
     * METODO GET: Captura las solicitudes entrantes a la raiz ("/") y a "/usuarios".
     * Se encarga de cargar la lista del servicio y enviarla a la vista HTML.
     * 
     * @param model Objeto contenedor compartido entre el controlador y la interfaz.
     * @return Nombre de la vista Thymeleaf (HTML) que renderizara los datos.
     */
    @GetMapping({"/", "/usuarios"})
    public String listarUsuarios(Model model) {
        // Enviar la coleccion al modelo de la vista bajo el identificador "listaUsuarios"
        model.addAttribute("listaUsuarios", usuarioService.listarTodosLosUsuarios());
        
        // Enviar un objeto vacio preparado para capturar los datos del nuevo formulario
        model.addAttribute("usuarioFormulario", new Usuario());
        
        // Retorna la pagina "usuarios.html" que crearemos en el siguiente paso
        return "usuarios";
    }

    /**
     * METODO POST: Recibe de forma segura los datos enviados desde el formulario HTML.
     * El Framework convierte automaticamente los campos del HTML en un objeto Java.
     * 
     * @param usuario Atributo enlazado que encapsula los datos diligenciados por el cliente.
     * @return Redireccion inmediata a la ruta GET para refrescar y visualizar la tabla actualizada.
     */
    @PostMapping("/usuarios/registrar")
    public String procesarRegistroUsuario(@ModelAttribute("usuarioFormulario") Usuario usuario) {
        // Ejecutar la operacion de guardado en el servicio
        usuarioService.registrarNuevoUsuario(usuario);
        
        // Redireccionar al metodo GET para evitar envios duplicados al refrescar la pantalla
        return "redirect:/usuarios";
    }
}
