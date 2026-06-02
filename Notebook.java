package com.loja;

public class Notebook {
    // atributos privados e imutáveis (sem setters)
    private final String processador;
    private final String memoriaRAM;
    private final String armazenamento;
    private final String placaVideo;
    private final String sistemaOperacional;

    // construtor privado que só pode ser chamado pelo Builder
    private Notebook(Builder builder) {
        this.processador = builder.processador;
        this.memoriaRAM = builder.memoriaRAM;
        this.armazenamento = builder.armazenamento;
        this.placaVideo = builder.placaVideo;
        this.sistemaOperacional = builder.sistemaOperacional;
    }

    public void exibirInfo() {
        System.out.println("Processador: " + processador);
        System.out.println("Memoria RAM: " + memoriaRAM);
        System.out.println("Armazenamento: " + armazenamento);
        System.out.println("Placa de Video: " + placaVideo);
        System.out.println("Sistema Operacional: " + sistemaOperacional);
        System.out.println("-------------------------------------------------");
    }

    // inner Class Estática com Fluent Interface
    public static class Builder {
        private String processador;
        private String memoriaRAM;
        private String armazenamento;
        private String placaVideo;
        private String sistemaOperacional;

        //metodos que retornam o proprio Builder (this) permitindo o encadeamento
        public Builder processador(String processador) {
            this.processador = processador;
            return this; // Fluent Interface
        }

        public Builder memoriaRAM(String memoriaRAM) {
            this.memoriaRAM = memoriaRAM;
            return this;
        }

        public Builder armazenamento(String armazenamento) {
            this.armazenamento = armazenamento;
            return this;
        }

        public Builder placaVideo(String placaVideo) {
            this.placaVideo = placaVideo;
            return this;
        }

        public Builder sistemaOperacional(String sistemaOperacional) {
            this.sistemaOperacional = sistemaOperacional;
            return this;
        }

        //metodo final que constroi e retorna o objeto imutavel
        public Notebook build() {
            return new Notebook(this);
        }
    }
}
