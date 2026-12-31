import java.util.Scanner;
public class Main{
  public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);

    System.out.println("Ingresa la edad:");
    int edad = scanner.nextInt();

    if(edad >120 || edad <0){
      System.out.println("Edad invalida.");
    }else if(edad >=60){
      System.out.println("Adulto mayor.");
    }else if(edad >=18){
      System.out.println("Adulto.");   
    }else if(edad >=13){
      System.out.println("Adolescente.");
      
    }else{
      System.out.println("Niño.");  
    }

  }
  
} 