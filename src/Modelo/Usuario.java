
package Modelo;

/**
 *
 * @author jorge
 */
public class Usuario {
    private int id;
    private String usuario;
    private String correo;
    private String password;

    public Usuario() {
    }

    public Usuario(int id, String usuario, String correo, String password) {
        this.id = id;
        this.usuario = usuario;
        this.correo = correo;
        this.password = password;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String pass) {
        this.password = pass;
    }
}
