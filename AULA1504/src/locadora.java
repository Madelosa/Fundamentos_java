import java.util.Scanner;

public class locadora {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
       
        int idade;
        String cnhValido;
        //perguntar ao usuario idade//
        System.out.println("Quantos anos você tem?: ");
        idade = teclado.nextInt();

        //limprar teclado//
        teclado.nextLine();

        //Perguntar ao usuario se tem cnh ativa//
        System.out.println("Possui Cnh ativa:");
        cnhValido = teclado.nextLine();

        //pode allugar//
        if (idade >= 21 && cnhValido.equals("sim")) {
            System.out.println("Você pode alugar um carro");
        //não pode alugar//   
        }else{
            System.out.println("Você nâo pode alugar um carro");
        }
    }
}
