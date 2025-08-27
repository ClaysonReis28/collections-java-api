package OperacoesBasicas;

import OperacoesBasicas.CarrinhoDeCompras;

public class Main {
    public static void main(String[] args) {
        CarrinhoDeCompras carrinho = new CarrinhoDeCompras();

        carrinho.adicionarItem("Notebook", 3500.00, 1);
        carrinho.adicionarItem("Mouse", 80.00, 2);
        carrinho.adicionarItem("Teclado", 150.00, 1);

        System.out.println("Itens no carrinho:");
        carrinho.exibirItens();

        System.out.println("\nValor total: R$" + carrinho.calcularValorTotal());

        carrinho.removerItem("Mouse");
        System.out.println("\nApós remover o mouse:");
        carrinho.exibirItens();

        System.out.println("\nValor total atualizado: R$" + carrinho.calcularValorTotal());
    }
}