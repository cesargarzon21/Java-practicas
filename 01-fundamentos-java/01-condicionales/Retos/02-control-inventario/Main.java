import java.util.Scanner;
public class Main{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    System.out.println("Ingrese inventario: ");
    int inventario = scanner.nextInt();

    if(inventario == 0){
      System.out.println("Producto agotado.");
    } else if(inventario <0){
      System.out.println("Inventario invalido.");
    }else{
      System.out.println("Producto disponible");
      if(inventario <= 5){
        System.out.println("Reabastecer");
      }
    }
  }
}