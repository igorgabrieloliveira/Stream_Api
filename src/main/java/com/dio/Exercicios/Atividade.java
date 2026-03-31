package com.dio.Exercicios;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

// Em um aplicativo de organização diária, você precisa listar as atividades concluídas para mostrar no painel.
// Missão: Retorne uma List<Atividade> contendo apenas as atividades que estão concluídas (isConcluida == true), ordenadas da mais antiga para a mais recente. (Dica: use .sorted(Comparator.comparing(...))).

class Atividade {
    String titulo; LocalDate data; boolean concluida;
    public Atividade(String titulo, LocalDate data, boolean concluida){
        this.titulo = titulo;
        this.data = data;
        this.concluida = concluida;
    }
    public LocalDate getData() { return data; }
    public boolean isConcluida() { return concluida; }

    @Override
    public String toString() {
        return ("""

                Titulo: %s
                Data: %s
                Concluido: """ + (this.isConcluida() ? " Sim\n" : " Nao\n")).formatted(this.titulo, this.data);
    }

    public static void main(String[] args) {
        List<Atividade> atividades = Arrays.asList(
            new Atividade("Estudar Java", LocalDate.of(2026, 3, 29), true),
            new Atividade("Criar BD", LocalDate.of(2026, 3, 31), false),
            new Atividade("Fazer deploy", LocalDate.of(2026, 3, 28), true)
        );        

        List<Atividade> atividadesConcluidasOrdenadas = atividades.stream().filter(Atividade::isConcluida).sorted((n1, n2) -> n1.getData().compareTo(n2.getData())).toList();

        System.out.println(atividadesConcluidasOrdenadas);
    }
}



