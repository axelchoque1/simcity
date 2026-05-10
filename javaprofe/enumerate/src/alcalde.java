public class alcalde {
  private String nombre;
  private String apellido;
  private int dinero;
  public alcalde(String nombre, String apellido){
    this.nombre = nombre;
    this.apellido = apellido;
    dinero = 1000000;
  }
  public void DatosAlcalde(){
    System.out.println("Nombre: "+nombre+" Apellido: "+ apellido +" Dinero: "+dinero );
  }
  public void TORG(){
    dinero +=1000000;
  }
  public String getNombre(){
    return nombre;
  }
  public String apellido(){
    return apellido;
  }
  public int getDinero(){
    return dinero;
  }
  public void restarPlata(int monto){
    dinero -= monto;
  }




}
