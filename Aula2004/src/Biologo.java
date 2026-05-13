import java.util.Scanner;

public class Biologo {
    public static void main(String[] args) throws Exception { 

        int pernas;
        Scanner teclado = new Scanner(System.in);

        System.out.println("Quantas pernas tem o animal?");
        pernas = teclado.nextInt();

        switch (pernas) {
            case 2:
                System.out.println("Bípede");
                
                break;
        
            case 4:
                System.out.println("Quadrupe");

                break;
            case 6:
                System.out.println("inseto");

                break;  

            case 8:
                System.out.println("Aracnido");

                break;

            case 100:
                System.out.println("cotopeia");

                break;

            default:
                System.out.println("Especie desconhecida");

        
        }


        /* 
        if(pernas == 2){
            System.out.println("Bípede!");
        }else if (pernas == 4){
             System.out.println("Quadrúoede!");
        }else if (pernas == 6){
             System.out.println("Inseto!");
        }else if (pernas == 8){
             System.out.println("Quadrúoede!");
        } else if (pernas == 100){
             System.out.println("Centopéia");
        } else{
             System.out.println("especie desconhecida");
    /* /* */
  







    }
}
