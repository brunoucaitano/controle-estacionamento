package Estacionamento;

import Carro.Carro;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        IEstacionamento estacionamento = new Estacionamento();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Estacionar carro");
            System.out.println("2. Remover carro");
            System.out.println("3. Gerar relatório diário");
            System.out.println("4. Sair");
            System.out.print("Escolha uma opção: ");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Digite a placa do carro: ");
                    String placa = scanner.nextLine();
                    System.out.print("Digite o horário de chegada: ");
                    int horaChegada = scanner.nextInt();
                    System.out.print("Digite o horário de saída (estimado): ");
                    int horaSaida = scanner.nextInt();
                    scanner.nextLine();  

                    estacionamento.estacionarCarro(new Carro(placa, horaChegada, horaSaida));
                    break;

                case 2:
                    System.out.print("Digite a placa do carro a ser removido: ");
                    String placaRemover = scanner.nextLine();
                    estacionamento.removerCarro(placaRemover);
                    break;

                case 3:
                    estacionamento.relatorioDiario();
                    break;

                case 4:
                    System.out.println("Encerrando programa...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }
}
