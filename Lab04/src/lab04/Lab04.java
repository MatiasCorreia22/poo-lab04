/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package lab04;
import lab04.ViewType;
/**
 *
 * @author IPS
 */
public class Lab04 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      System.out.println(">>>>>>>>>>>> NÍVEL 1 <<<<<<<<<<<<");
      System.out.println("1º vista para o " + ViewType.RIVER);
      System.out.println("2º vista para o " + ViewType.CITY);
      System.out.println("3º vista para o " + ViewType.MOUNTAIN);
      
      System.out.println(">>>>>>>>>>>> NÍVEL 2 <<<<<<<<<<<<");
      Room testRoom = new Room(3, "Bobs room", RIVER,true, (byte) 4, 74.25);
      
      
      System.out.println(testRoom);
    }
    
}
