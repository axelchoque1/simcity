public class edificio {
  private String nombre;
  private String tipo;
  private String seguridad;
  private String prev_incendios;
  private String felicidad;
  private String precio;

  public edificio(String nombre, String tipo,
                  String seguridad, String Prev_incendios,
                  String felicidad, String precio)
  {
    this.nombre = nombre;
    this.tipo = tipo;
    this.seguridad = seguridad;
    this.prev_incendios = Prev_incendios;
    this.felicidad = felicidad;
    this.precio = precio;
  }

  public int getPrecio(){
    return Integer.parseInt(precio);
  }
  public String getNombre(){
    return nombre;
  }
  public String getTipo(){
    return tipo;
  }
  public String getSeguridad(){
    return seguridad;
  }
  public String getFelicidad(){
    return felicidad;
  }
  public String prev_incendios(){
    return prev_incendios;
  }

}
