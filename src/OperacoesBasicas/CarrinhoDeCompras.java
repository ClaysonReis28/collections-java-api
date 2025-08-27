package OperacoesBasicas;

import java.util.ArrayList;
import java.util.List;

public class CarrinhoDeCompras {
    private final List<Item> items;

    public CarrinhoDeCompras() {
        this.items = new ArrayList<>();
    }

    public void adicionarItem(String nome, double preco, int quantidade) {
        items.add(new Item(nome, preco, quantidade));
    }

    public void removerItem(String nome) {
        items.removeIf(item -> item.getNome().equalsIgnoreCase(nome));
    }

    public double calcularValorTotal() {
        double total = 0;
        for (Item item : items) {
            total += item.getValorTotal();
        }
        return total;
    }

    public void exibirItens() {
        if (items.isEmpty()) {
            System.out.println("O carrinho está vazio.");
        } else {
            for (Item item : items) {
                System.out.println(item);
            }
        }
    }
}
