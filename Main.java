package com.loja;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("monte seu notebook aqui!");
        System.out.println("escolha as pecas.\n");

        String processador = escolherOpcao(scanner, "Processador", 
            new String[]{"Intel Core i5", "Intel Core i7", "Intel Core i9", "AMD Ryzen 5", "AMD Ryzen 7"});
            
        String memoriaRAM = escolherOpcao(scanner, "Memoria RAM", 
            new String[]{"8GB DDR4", "16GB DDR4", "32GB DDR5", "64GB DDR5"});
            
        String armazenamento = escolherOpcao(scanner, "Armazenamento", 
            new String[]{"SSD 256GB", "SSD 512GB", "SSD 1TB", "SSD 2TB M.2 NVMe"});
            
        String placaVideo = escolherOpcao(scanner, "Placa de Video", 
            new String[]{"Graficos Integrados", "NVIDIA RTX 3060", "NVIDIA RTX 4070", "NVIDIA RTX 4090"});
            
        String sistemaOperacional = escolherOpcao(scanner, "Sistema Operacional", 
            new String[]{"Windows 11 Home", "Windows 11 Pro", "Ubuntu Linux", "Sem SO"});

        // Construindo o notebook 
        Notebook meuNotebook = new Notebook.Builder()
                .processador(processador)
                .memoriaRAM(memoriaRAM)
                .armazenamento(armazenamento)
                .placaVideo(placaVideo)
                .sistemaOperacional(sistemaOperacional)
                .build();

        System.out.println("\n[Seu Notebook Customizado]");
        meuNotebook.exibirInfo();
        
        scanner.close();
    }

    private static String escolherOpcao(Scanner scanner, String peca, String[] opcoes) {
        System.out.println("Escolha a opcao de " + peca + ":");
        for (int i = 0; i < opcoes.length; i++) {
            System.out.println((i + 1) + " - " + opcoes[i]);
        }
        
        int escolha = -1;
        while (escolha < 1 || escolha > opcoes.length) {
            System.out.print("Digite o numero da opcao: ");
            try {
                escolha = Integer.parseInt(scanner.nextLine().trim());
                if (escolha < 1 || escolha > opcoes.length) {
                    System.out.println("Opcao invalida. Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada invalida. Digite um numero.");
            }
        }
        
        System.out.println(">> " + opcoes[escolha - 1] + " selecionado.\n");
        return opcoes[escolha - 1];
    }
}
