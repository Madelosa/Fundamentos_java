import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner teclado = new Scanner(System.in);
        String nomeFuncionario;
        int anosDaEmpresa;
        double bonus;
        int opcao;

        do {
            System.out.println("Digite a operação");
            System.out.println("1 - calcular bonus");
            System.out.println("2 - Salir do sistema");
            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:

                    System.out.println("Digite o nome do funcionario: ");
                    nomeFuncionario = teclado.nextLine();

                    System.out.println("Quantos anos de empresa tem esse funcionario? : ");
                    anosDaEmpresa = teclado.nextInt();

                    bonus = calcularPremio(anosDaEmpresa);

                    if (nomeFuncionario.equals("Gerente")) {
                        bonus = bonus + 1000;

                    }
                    System.out.println("Bonus de R$ " + bonus);
                    break;

                case 2:

                    System.out.println("Saindo do sistema");
                    break;

                default:
                    System.out.println("Operação invalida");
            }
        } while (opcao != 2);
    }

    public static double calcularPremio(int anosTrabalhados) {
        return anosTrabalhados * 200;
    }
}
