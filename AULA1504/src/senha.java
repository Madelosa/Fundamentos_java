import java.util.Scanner;

public class senha {
  public static void main(String[] args) {
     Scanner teclado = new Scanner(System.in); 
        String senha = "admin123";
        //Solicitar senha//
        System.out.println("Digite sua senha: ");
            senha = teclado.nextLine();
        //Se for correta//
        if (senha.equals("admin123")) {
            System.out.println("Login efetuado com sucesso ");
        }else  {
            System.out.println("Senha Incorreta. Acesso Negado ");
        }
    }
}
    