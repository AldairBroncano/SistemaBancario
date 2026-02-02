package pe.com.model;

public class Usuario {

    private int id;
    private String nombre;
    private String dni;
    private String email;
    private String password;
    private int intentosFallidos;
    private boolean bloqueado;

    public Usuario(int id,String nombre, String dni, String email,  String password) {
        this.id = id;
        this.dni = dni;
        this.email = email;
        this.nombre = nombre;
        this.intentosFallidos = 0;
        this.bloqueado = false;
        this.password = password;
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIntentosFallidos() {
        return intentosFallidos;
    }

    public void setIntentosFallidos(int intentosFallidos) {
        this.intentosFallidos = intentosFallidos;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
