
public class ciudad {
  private String nombre_ciudad;
  private int cant_edificios;
  private int seguridad;
  private int prev_incendios;
  private int felicidad;
  public ciudad(String nombre_ciudad) {
    this.nombre_ciudad = nombre_ciudad;
    cant_edificios = 0;
    seguridad = 0;
    prev_incendios = 0;
    felicidad = 0;
  }
  public void sumar_edificios(edificio edificio){
    cant_edificios++;
    sumar_seguridad(Integer.parseInt(edificio.getSeguridad()));
    sumar_prev_incendios(Integer.parseInt(edificio.prev_incendios()));
    sumar_felicidad(Integer.parseInt(edificio.getFelicidad()));

  }
  public void cant_edificios(){
    System.out.println(cant_edificios);
  }

  public void sumar_seguridad(int cant_seguridad){
    seguridad += cant_seguridad;
  }
  public void sumar_prev_incendios(int cant_prev_incendios){
    prev_incendios += cant_prev_incendios;
  }
  public void sumar_felicidad(int cant_felicidad){
    felicidad += cant_felicidad;
  }
  public void Datos_ciudad(){
    System.out.println("Nombre del ciudad: " + nombre_ciudad);
    System.out.println("Cant_edificios: " + cant_edificios+ " seguridad: " + seguridad);
    System.out.println("Prevencion contra incendios: " + prev_incendios + " felicidad: " + felicidad);

  }
}
