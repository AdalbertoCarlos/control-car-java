import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Carro carro = new Carro();

        int opcao = -1;

        while (opcao != 0) {

            exibirMenu();

            try {

                System.out.print("Escolha uma opção: ");
                opcao = scan.nextInt();

                switch (opcao) {

                    case 1:
                        carro.ligar();
                        break;

                    case 2:
                        carro.desligar();
                        break;

                    case 3:
                        carro.acelerar();
                        break;

                    case 4:
                        carro.desacelerar();
                        break;

                    case 5:
                        System.out.print("Informe a marcha desejada (0 a 6): ");
                        int novaMarcha = scan.nextInt();
                        carro.trocarMarcha(novaMarcha);
                        break;

                    case 6:
                        carro.verificarVelocidade();
                        break;

                    case 7:
                        carro.virarDireita();
                        break;

                    case 8:
                        carro.virarEsquerda();
                        break;

                    case 0:
                        System.out.println("Sistema encerrado com sucesso.");
                        break;

                    default:
                        System.out.println("Opção inválida. Tente novamente.");
                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite apenas números inteiros.");
                scan.nextLine();
            }
        }

        scan.close();
    }

    private static void exibirMenu() {

        System.out.println("\n======= CONTROLE DO VEÍCULO =======");
        System.out.println("1 - Ligar veículo");
        System.out.println("2 - Desligar veículo");
        System.out.println("3 - Acelerar");
        System.out.println("4 - Desacelerar");
        System.out.println("5 - Trocar marcha");
        System.out.println("6 - Verificar velocidade");
        System.out.println("7 - Virar à direita");
        System.out.println("8 - Virar à esquerda");
        System.out.println("0 - Sair");
        System.out.println("===================================");
    }
}