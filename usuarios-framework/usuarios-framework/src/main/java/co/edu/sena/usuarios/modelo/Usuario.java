package co.edu.sena.usuarios.modelo;

/**
 * Clase Entidad que representa la estructura de datos de un Usuario.
 * Cumple con los estandares de codificacion JavaBeans y convenciones CamelCase.
 * 
 * @author Jhoan Sebastian Suarez Castaño
 * @version 1.0
 */
public class Usuario {

    // Atributos privados encapsulados para garantizar la integridad de los datos
    private int id;
    private String nombreCompleto;
    private String correoElectronico;
    private String rolSistema;

    /**
     * Constructor vacio por defecto. Obligatorio para frameworks basados en Java.
     */
    public Usuario() {
    }

    /**
     * Constructor parametrizado para la instanciacion rapida de nuevos registros.
     * 
     * @param nombreCompleto    Nombre y apellido del usuario registrado.
     * @param correoElectronico Cuenta de correo institucional o personal.
     * @param rolSistema        Privilegios dentro de la aplicacion (Admin, Desarrollador, etc).
     */
    public Usuario(String nombreCompleto, String correoElectronico, String rolSistema) {
        this.nombreCompleto = nombreCompleto;
        this.correoElectronico = correoElectronico;
        this.rolSistema = rolSistema;
    }

    // ==========================================
    // METODOS DE ACCESO (GETTERS Y SETTERS)
    // ==========================================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getRolSistema() {
        return rolSistema;
    }

    public void setRolSistema(String rolSistema) {
        this.rolSistema = rolSistema;
    }
}
