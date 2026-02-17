import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner entrada = new Scanner(System.in);

        int op = 12;

        while (op != 0) {

            System.out.println("============== TABUADA ==============");
            System.out.println("- 1       - 4     - 7     - 10");
            System.out.println("- 2       - 5     - 8     - 11(Todos)");
            System.out.println("- 3       - 6     - 9     - 0 (sair)");
            System.out.println("=====================================");
            System.out.print("Escolha uma Opção: ");
            op = entrada.nextInt();

            switch (op) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    System.out.println("============ TABUADA DO "+ op + " ===========");
                    for (int n = 1; n <= 10; n++) {
                        System.out.println(op + " X " + n + " = " + (op * n));
                    }
                    break;

                case 11:
                    System.out.println("--------- TODAS AS TABUADAS --------- ");
                    for (int i = 1; i < 11; i++) {

                        System.out.println("============ TABUADA DO " + i + " ===========");

                        for (int n = 1; n < 11; n++) {
                            System.out.println(i + " X " + n + " = " + (i * n));
                        }

                    }

                    break;
                case 0:
                    System.out.println("Encerrando o Programa...");
                    break;
                default:
                    System.out.println("Opção inválida!!");
                    break;
            }

        }

    }

}
