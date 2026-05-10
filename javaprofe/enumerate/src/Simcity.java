import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.List;

public class Simcity {
 static List<edificio> edificios = new ArrayList<edificio>();
 static List<edificio> e_ciudad = new ArrayList<edificio>();
 int energia = 0;
 int agua = 0;
 int policia = 0;
 int bomberos = 0;

  public void main(String[] args) {

    alcalde alcalde = CrearAlcalde();

    ciudad ciudad = CrearCiudad();
    CargarArchivo();
    comprar_edificios(ciudad,alcalde);
    JuegoMenu(alcalde,ciudad);
  }

  public static void CargarArchivo() {
    File archivo = new File("C:\\Users\\Gaxel\\Downloads\\javaprofe\\enumerate\\src\\Edificios.txt");
    // eliminar llaves into coma del final into comas interiores
    //
    try (Scanner lector = new Scanner(archivo)) {
      while (lector.hasNextLine()) {
        String linea = lector.nextLine();
        linea = linea.substring(1, linea.length() - 2);
        String[] datos = linea.split(",");
        for (int i = 0; i < datos.length; i++) {
          datos[i] = datos[i].substring(1, datos[i].length() - 1);
        }
        edificio edificio = new edificio(datos[0], datos[1], datos[2], datos[3], datos[4], datos[5]);
        edificios.add(edificio);
      }
    } catch (FileNotFoundException e) {
      System.out.println("No se encontro el archivo bla bla bla");
    }
  }

  public static alcalde CrearAlcalde() {
    Scanner scan = new Scanner(System.in);
    System.out.println("Cree su alcalde");
    System.out.println("Ingrese nombre y apellido");
    alcalde alcalde = new alcalde(scan.nextLine(), scan.nextLine());
    return alcalde;
  }

  public static ciudad CrearCiudad() {
    Scanner scan = new Scanner(System.in);
    System.out.println("Ingrese el nombre de su ciudad");
    ciudad ciudad = new ciudad(scan.nextLine());
    return ciudad;
  }

  public static void DatosEdificios() {
    int i = 0;
    for(edificio edificio : edificios) {
      System.out.println("Nombre: "+edificio.getNombre()+"| Precio: "+edificio.getPrecio()+"| ID "+ i);
      System.out.println("Tipo: "+edificio.getTipo()+"| Seguridad: "+edificio.getSeguridad());
      System.out.println("Felicidad: "+edificio.getFelicidad()+"| Prev.Incendios: "+edificio.prev_incendios());
      System.out.println("----------------------------");
      i+=1;
    }
  }
  public void comprar_edificios(ciudad ciudad, alcalde alcalde){
    Scanner scan = new Scanner(System.in);
    DatosEdificios();
    String opcion = "";
    System.out.println("Debera comprar un edificio publico de cada tipo obligatoriamente");
    System.out.println("Type 'torg' to gain 1M");
    do{

      System.out.println("Ingrese el ID del edificio a comprar");
      System.out.println("Saldo actual: "+alcalde.getDinero());
      opcion = scan.nextLine().toLowerCase();
      if(!opcion.equals("salir")&&!opcion.equals("torg")){
        for(int i = 0; i < edificios.size()-1; i++){
          if(edificios.get(Integer.parseInt(opcion)).equals(edificios.get(i))
                                              &&
            alcalde.getDinero()>=edificios.get(Integer.parseInt(opcion)).getPrecio())
          {
            /* 6/7/8 -- energia
            *  10/11/12 -- agua
            *  13/14/15/16 -- seguridad
            *  17/18/19/20 -- bomberos
            * */
            if(Restricciones(edificios.get(Integer.parseInt(opcion)))){
              alcalde.restarPlata(edificios.get(Integer.parseInt(opcion)).getPrecio());
              e_ciudad.add(edificios.get(Integer.parseInt(opcion)));
              ciudad.sumar_edificios(edificios.get(Integer.parseInt(opcion)));
            }
          }
        }
      }

      if(opcion.equals("torg")){
        alcalde.TORG();
      }
      for(edificio x :e_ciudad)
      {
        System.out.println(x.getNombre());
      }

    }while(!opcion.equals("salir"));
    System.out.println("---------------");
    ciudad.Datos_ciudad();


  }

  public boolean Restricciones(edificio edificioA){
    switch(edificioA.getTipo())
    {
      case "Seguridad":
        if(policia>=1)
        {
          System.out.println("Ya posees un edificio de seguridad");
          return false;
        }else{
          System.out.println("Compraste UN edificio de seguridad");
          policia+=1;
          return true;
        }
      case "Incendios":
        if(bomberos>=1)
        {
          System.out.println("Ya posees un edificio contra incendios");
          return false;
        }else{
          System.out.println("Compraste UN edificio contra incendios");
          bomberos+=1;
          return true;
        }
      case "Planta energética":
        if(energia>=1)
        {
          System.out.println("Ya posees un edificio de energia");
          return false;
        }else{
          System.out.println("Compraste UN edificio de energia");
          energia+=1;
          return true;
        }
      case "Planta de agua":
        if(agua>=1)
        {
          System.out.println("Ya posees una planta de agua");
          return false;
        }else{
          System.out.println("Compraste UNA planta de agua");
          agua+=1;
          return true;
        }
      default:
        return true;
    }

  }
  public void menu(){ // sigo con esto
    System.out.println("1. Datos alcalde | Lista de edificios publicos comprados");
    System.out.println("2. Promedio de seguridad de la ciudad");
    System.out.println("3. Promedio de prevencion contra incendios de la ciudad");
    System.out.println("4. Promedio de felicidad de la gente que vive en la ciudad");
    System.out.println("5. Edificio publico de mayor valor y menor valor");
    System.out.println("6. Dinero total utilizado para invertir en la ciudad");
    System.out.println("7. Edificio publico que mas aporta mas felicidad a la city");
    System.out.println("8. Salir");
  }
  public float Divisor(String variable){
    int contador = 0;
    for(edificio ed: e_ciudad) {
      if(ed.getTipo().equals(variable));
      contador++;
    }

    return e_ciudad.size()/contador;
  }
  public void ed_may_men(){
    int mayor = e_ciudad.get(0).getPrecio();
    int menor = e_ciudad.get(0).getPrecio();
    int indice1 = 0;
    int indice2 = 0;
    for(int i = 0; i<e_ciudad.size()-1; i++){
      if(mayor<e_ciudad.get(i).getPrecio())
      {
        mayor = e_ciudad.get(i).getPrecio();
        indice1 = i;
      }
    }

    for(int j = 0; j<e_ciudad.size()-1; j++){
      if(menor>e_ciudad.get(j).getPrecio())
      {
        menor = e_ciudad.get(j).getPrecio();
        indice2 = j;
      }
    }
    System.out.println("Edificio de mayor precio: "+e_ciudad.get(indice1).getNombre()+ "-- " +
            "Precio: "+e_ciudad.get(indice1).getPrecio());
    System.out.println("Edificio de menor precio: "+e_ciudad.get(indice2).getNombre()+ "-- " +
            "Precio: "+e_ciudad.get(indice2).getPrecio());


  }
  public void DineroUtilizado(){
    int dinerototal= 0;
    for(edificio ed: e_ciudad){
      dinerototal += ed.getPrecio();
    }
    System.out.println("Dinero total desenfundado: "+dinerototal);
  }
  public void FelicidadAporte(){
    int mayor = Integer.parseInt(e_ciudad.get(0).getFelicidad());
    int indice1 = 0;
    for(int i = 0; i<e_ciudad.size()-1; i++){
      if(mayor<Integer.parseInt(e_ciudad.get(0).getFelicidad()))
      {
        mayor = Integer.parseInt(e_ciudad.get(0).getFelicidad());
        indice1 = i;
      }
    }
    System.out.println("El edificio que mas aporta felicidad en la ciudad es: "+e_ciudad.get(indice1).getNombre());
  }
  public void JuegoMenu(alcalde alcalde, ciudad ciudad){
    String opcion="";
    do {

      Scanner scan = new Scanner(System.in);
      menu();
      opcion = scan.nextLine().toLowerCase();
      switch(opcion){
        case "1":
          alcalde.DatosAlcalde();
          System.out.println("Edificios publicos:");
          for(edificio x :e_ciudad){
            if(x.getTipo().equals("Seguridad")||x.getTipo().equals("Incendios")
                    ||
                    x.getTipo().equals("Planta de agua")|| x.getTipo().equals("Planta energética"))
            {
              System.out.println(x.getNombre());
            }
          }
          break;
        case "2":
          float promedio = Divisor("Seguridad");
          System.out.println("Promedio de seguridad: "+promedio);
          break;
        case "3":
          float promedio2 = Divisor("Incendios");
          System.out.println("Promedio de incendios "+promedio2);
          break;
        case "4":
          int contador_felicidad = 0;
          for(edificio ed: e_ciudad) {
            contador_felicidad+=Integer.parseInt(ed.getFelicidad());
          }

          System.out.println("Promedio de felicidad "+contador_felicidad/e_ciudad.size());
          break;
        case "5":
          ed_may_men();
          break;
        case "6":
          DineroUtilizado();
          break;
        case "7":
          FelicidadAporte();
          break;
      }
    }while(!opcion.equals("8"));
  }

}



