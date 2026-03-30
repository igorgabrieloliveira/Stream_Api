package com.dio;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;


public class PredicateEx {
    public static void main(String[] args) {
        List<String> palavras = Arrays.asList("Java", "Kotlin", "Python", "Javascript", "C", "Go", "Ruby");

        Predicate<String> maisDeCincoCaracteres = palavra -> palavra.length() > 5;
        //Sempre que for um predicate tem que ter um retorno booleano

        palavras.stream().filter(maisDeCincoCaracteres).forEach(n -> System.out.println(n));
        palavras.stream().filter(p -> p.length() > 5)
        .forEach(n -> System.out.println(n));
    }   
}
