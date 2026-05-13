import java.util.Scanner;

public class login {
    public static void main(String[] args) {  

String senhaCorreta = "java123";
String senhaDigitada;
Scanner teclado = new Scanner(System.in);

do{

    System.out.println("Digite a senha: ");
    senhaDigitada = teclado.nextLine(); 

if (!senhaDigitada.equals(senhaCorreta)) {
    System.out.println("Senha incorreta! tente novamente ");
}

} while (!senhaDigitada.equals(senhaCorreta)); 

    System.out.println("Acesso liberado.");
    teclado.close();
   } 
}

