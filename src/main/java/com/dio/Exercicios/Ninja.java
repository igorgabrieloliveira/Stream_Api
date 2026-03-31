package com.dio.Exercicios;

import java.util.Arrays;
import java.util.List;

// Você tem uma lista de personagens, mas o Hokage pediu um relatório específico.
// Missão: Retorne uma List<String> contendo apenas os nomes dos ninjas que têm mais de 1000 de chakra, e o resultado deve vir todo em LETRAS MAIÚSCULAS.

class Ninja {
    String nome; int chakra;
    public Ninja(String nome, int chakra) { this.nome = nome; this.chakra = chakra; }
    public String getNome() { return nome; }
    public int getChakra() { return chakra; }

    public static void main(String[] args) {
        List<Ninja> ninjas = Arrays.asList(
            new Ninja("Naruto", 5000),
            new Ninja("Sakura", 800),
            new Ninja("Kakashi", 1500),
            new Ninja("Shikamaru", 600)
        );  
        
        List<String> nameNinjas = ninjas.stream().filter(n -> n.getChakra() > 1000).map(n -> n.getNome().toUpperCase()).toList();
        
        System.out.println(nameNinjas);
    }

}

