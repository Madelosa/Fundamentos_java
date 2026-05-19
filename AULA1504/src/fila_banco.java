import java.util.Scanner;

public class fila_banco {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int idade;
        String gestante;
        String pcd;

        //Perguntar idade ao usuario//
        System.out.println("Quantos anos você tem? :");
        idade = teclado.nextInt();
        //Limpar teclado//
        teclado.nextLine();
        //perguntar se for gestante//
        System.out.println("Você é gestante? (sim/nâo) :");
        gestante = teclado.nextLine();
        //perguntar se for pcd//
        System.out.println("Você é pcd? (sim/nâo):");
        pcd = teclado.nextLine();

        if (idade >= 65 || gestante.equals("sim") || pcd.equals("sim")) {
            System.out.println("Fila prioritaria");

        }else{
            System.out.println("Fila Comum");
        }
            
        }
    }

