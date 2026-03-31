package com.dio.Exercicios;

import java.util.Arrays;
import java.util.List;

class PedidoHamburguer {
    int numeroDaMesa;
    String status; // Pode ser "ENTREGUE", "CANCELADO" ou "PREPARANDO"
    
    public PedidoHamburguer(int numeroDaMesa, String status) {
        this.numeroDaMesa = numeroDaMesa; this.status = status;
    }
    public String getStatus() { return status; }

//Um cliente clicou no botão "Finalizar Expediente" no painel da hamburgueria. Mas, como regra de negócio, o sistema não pode deixar fechar o caixa se houver algum pedido com o status "PREPARANDO".

// Missão: Retorne um boolean (true ou false) verificando se existe algum pedido na lista com o status igual a "PREPARANDO". Use o método .anyMatch().

    public static void main(String[] args) {
        List<PedidoHamburguer> pedidosDeHoje = Arrays.asList(
            new PedidoHamburguer(12, "ENTREGUE"),
            new PedidoHamburguer(4, "PREPARANDO"),
            new PedidoHamburguer(7, "ENTREGUE")
        );

        Boolean pedidoExists = pedidosDeHoje.stream().anyMatch(n -> n.getStatus().equals("PREPARANDO"));
        System.out.println(pedidoExists);
    }
}


