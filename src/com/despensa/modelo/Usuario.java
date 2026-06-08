package com.despensa.modelo;

public class Usuario extends Persona {
    private int idUsuario;
    private String usuario;
    private String contrasena;
    private String rol;
    private boolean activo;

    public Usuario() {
    }

    public Usuario(String nombre, String apellido, String email, String telefono,
                   String usuario, String contrasena, String rol) {
        super(nombre, apellido, email, telefono);
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.activo = true;
    }

    public Usuario(int idUsuario, String nombre, String apellido, String email,
                   String telefono, String usuario, String contrasena, String rol, boolean activo) {
        super(nombre, apellido, email, telefono);
        this.idUsuario = idUsuario;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.activo = activo;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String getTipoEntidad() {
        return "Usuario";
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "idUsuario=" + idUsuario +
                ", nombre='" + getNombre() + '\'' +
                ", apellido='" + getApellido() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", usuario='" + usuario + '\'' +
                ", rol='" + rol + '\'' +
                ", activo=" + activo +
                '}';
    }
}
