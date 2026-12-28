public class Main {
  public static void main(String[] args) {
    
  //Cliente cliente = new Cliente("1234","Carlos","carlos@gmail.com","3001234567");
    Cliente clientePrueba = new Cliente("1234", "   Ana  ", "   ana@gmail.com","   3111234567");

    //cliente.setNombre(null);
    //System.out.println("Nombre despues de validar: "+cliente.getNombre());
    /*
     
     clientePrueba.setCorreo("ana@gmail.com");
    System.out.println("Correo 1: "+ clientePrueba.getCorreo());

    clientePrueba.setCorreo("ana@gmail.");
    System.out.println("Correo 2: "+ clientePrueba.getCorreo());

    clientePrueba.setCorreo("ana@.com");
    System.out.println("Correo 3: "+ clientePrueba.getCorreo());

    clientePrueba.setCorreo("@gmail.com");
    System.out.println("Correo 4: "+ clientePrueba.getCorreo());

    clientePrueba.setCorreo("anagmail.com");
    System.out.println("Correo 5: "+ clientePrueba.getCorreo());*/

    
    System.out.println("Identificación: "+ clientePrueba.getIdentificacion());
    System.out.println("Nombre: "+ clientePrueba.getNombre());
    System.out.println("Correo: "+clientePrueba.getCorreo());
    System.out.println("Telefono: "+clientePrueba.getTelefono());
    
  }
}
