package com.dio;

import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class SupplierEx {
   public static void main(String[] args) {
        Supplier<String> saudacao = () -> "Ola, seja bem-vindo(a)!";

        List<String> listaSaudacoes = Stream.generate(saudacao).limit(5).toList();
        listaSaudacoes.forEach(n -> System.out.println(n));
        listaSaudacoes.forEach(System.out::println);

   }
}
