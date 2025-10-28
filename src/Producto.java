

public class Producto {

	public String codigo; // no vacío y tiene exactamente 8 caracteres alfanuméricos.
	public String nombre; // no está vacío y su longitud entre 3 y 50.
	public double precio; // es double positivo (>0)
	public String categoria; // pertenece al conjunto ["HOGAR","TECNO","ALIMENTOS"] sin importar mayúsculas.
	
	
	public String getCategoria() {
		return categoria;
	}
	public void setCategoria(String categoria) {
		this.categoria = categoria;
	}
	public String getCodigo() {
		return codigo;
	}
	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	public Producto() {
		super();
		this.codigo = codigo;
		this.nombre = nombre;
		this.precio = precio;
		this.categoria = categoria;
	}

		
	}
	
	
	
	

