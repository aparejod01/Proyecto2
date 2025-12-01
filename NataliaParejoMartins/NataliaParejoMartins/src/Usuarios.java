

public class Usuarios {
	private int id_usuario;
	private String nombre_completo, email, contrasena;
	private double reputacion;
	
	public Usuarios(int id_usuario, String nombre_completo, String email, String contrasena, double reputacion) {
		
		this.id_usuario = id_usuario;
		this.nombre_completo = nombre_completo;
		this.email = email;
		this.contrasena = contrasena;
		this.reputacion = reputacion;
	}

	public int getId_usuario() {
		return id_usuario;
	}

	public void setId_usuario(int id_usuario) {
		this.id_usuario = id_usuario;
	}

	public String getNombre_completo() {
		return nombre_completo;
	}

	public void setNombre_completo(String nombre_completo) {
		this.nombre_completo = nombre_completo;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getContrasena() {
		return contrasena;
	}

	public void setContrasena(String contrasena) {
		this.contrasena = contrasena;
	}

	public double getReputacion() {
		return reputacion;
	}

	public void setReputacion(double reputacion) {
		this.reputacion = reputacion;
	}

	@Override
	public String toString() {
		return "Usuarios [id_usuario=" + id_usuario + ", nombre_completo=" + nombre_completo + ", email=" + email
				+ ", contrasena=" + contrasena + ", reputacion=" + reputacion + "]";
	}
	
	
	
	
}
