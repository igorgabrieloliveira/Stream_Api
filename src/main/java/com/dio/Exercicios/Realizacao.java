package com.dio.Exercicios;

import java.util.Arrays;
import java.util.List;

class Realizacao {
    String descricao;
    boolean isDestaque;
    
    public Realizacao(String descricao, boolean isDestaque) {
        this.descricao = descricao; this.isDestaque = isDestaque;
    }
    public String getDescricao() { return descricao; }
    public boolean isDestaque() { return isDestaque; }

//No servidor do Quadro da Sala, você precisa enviar para o Front-End apenas as realizações que os usuários marcaram como "Destaque" no dia de hoje, para exibi-las em um carrossel bonito. E você só quer enviar o texto (String), não o objeto inteiro.

// Missão: Retorne uma List<String> contendo apenas a descricao das realizações onde isDestaque for true.


    public static void main(String[] args) {
        List<Realizacao> mural = Arrays.asList(
            new Realizacao("Terminei a API em Node", true),
            new Realizacao("Configurei o Linux", false),
            new Realizacao("Entendi Streams no Java!", true)
        );
        List<String> realizacoesDestaque = mural.stream().filter(n -> n.isDestaque()).map(n -> n.getDescricao()).toList();
        System.out.println(realizacoesDestaque);
        
    }
}


// ESCREVA SUA STREAM AQUI:
// List<String> textosParaOcarrossel = mural.stream()...