package com.dio.Exercicios;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

class Aluno {
    String nome;
    String matricula;
    
    public Aluno(String nome, String matricula) {
        this.nome = nome; this.matricula = matricula;
    }
    public String getMatricula() { return matricula; }
    public String getNome() { return nome; }

//No sistema acadêmico, você tem uma fila de alunos aguardando aprovação. Você precisa encontrar quem é o aluno dono da matrícula número 202610.

// Missão: Encontre e retorne o primeiro aluno que tenha a matrícula exata "202610". Como a busca pode não achar ninguém, o resultado deve ser do tipo Optional<Aluno>. Use .filter() e .findFirst().
    @Override
    public String toString() {
        return """

                Aluno: %s
                Matricula: %s
                """.formatted(this.getNome(), this.getMatricula());
    }

    public static void main(String[] args) {
        List<Aluno> filaDeMatricula = Arrays.asList(
            new Aluno("João", "202501"),
            new Aluno("Naruto", "202610"),
            new Aluno("Maria", "202699")
        );

        Optional<Aluno> aluno = filaDeMatricula.stream().filter(n -> n.getMatricula().equals("202610")).findFirst();
        System.out.println(aluno);
    }
}


// ESCREVA SUA STREAM AQUI:
// Optional<Aluno> alunoEncontrado = filaDeMatricula.stream()...