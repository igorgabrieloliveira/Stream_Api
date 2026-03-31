package com.dio.Exercicios;

import java.util.Arrays;
import java.util.List;

// Fim de expediente. Precisamos saber quanto dinheiro entrou apenas com os pedidos que foram "ENTREGUES".
// Missão: Calcule e retorne a soma total (um double) do valor dos pedidos entregues. (Dica Sênior: pesquise sobre a máquina .mapToDouble() e a operação terminal .sum()).

class Pedido {
    int id; double valorTotal; String status;
    public Pedido(int id, double valorTotal, String status){
        this.id = id;
        this.valorTotal = valorTotal;
        this.status = status;
    }
    public double getValorTotal() { return valorTotal; }
    public String getStatus() { return status; }

    public static void main(String[] args) {
        List<Pedido> pedidos = Arrays.asList(
            new Pedido(1, 45.50, "ENTREGUE"),
            new Pedido(2, 30.00, "CANCELADO"),
            new Pedido(3, 55.00, "ENTREGUE")
        );    
        
        Double somaTotal = pedidos.stream().mapToDouble(n -> n.getValorTotal()).sum();
        System.out.println(somaTotal);
    }
}

