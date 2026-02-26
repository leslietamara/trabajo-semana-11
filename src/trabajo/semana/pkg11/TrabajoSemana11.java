
package trabajo.semana.pkg11;
import java.util.Scanner;


public class TrabajoSemana11 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][]matriz = new int[5][5];

      for (int i = 0; i<5; i++){
          for (int j = 0; j<5; j++){
          System.out.print("Valor de Matriz["+i+"]["+j+"]:");
          matriz[i][j] = sc.nextInt();
          } 
        }
      
     System.out.println("MATRIZ INGRESADA");
     
     for (int i=0; i<5;i++){
         for(int j=0;j<5; j++){
             
             System.out.print(matriz [i][j] + "\t");
         }
         System.out.println();
     }  
   }
}

