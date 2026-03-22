package atividade;

import java.util.ArrayList;
import java.util.List;

public class Cofrinho {
    // Inclusão da lista para armazenamento das moedas
    private List<Moeda> listaMoedas; 

    public Cofrinho() {
        
        this.listaMoedas = new ArrayList<>();
    }

    public void adicionar(Moeda m) {
        this.listaMoedas.add(m);
        System.out.println("Moeda adicionada: " + m.toString());
    }

    public void remover(Moeda m) {
        // Utilização de equals() e toString() para remoção correta
        boolean removido = this.listaMoedas.remove(m);
        if (removido) {
            System.out.println("Moeda removida: " + m.toString());
        } else {
            System.out.println("Moeda não encontrada no cofrinho.");
        }
    }

    public void listagemMoedas() {
        if (this.listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio.");
            return;
        }

        System.out.println("Moedas no Cofrinho");
        for (Moeda m : this.listaMoedas) {
            // Aplicação do polimorfismo no info() de cada classe filha.
            m.info(); 
        }
       
    }

    public double totalConvertido() {
        double total = 0;
        
        if (this.listaMoedas.isEmpty()) {
            return total;
        }

        for (Moeda m : this.listaMoedas) {
            // Aplicação do polimorfismo no converter() de cada classe filha, para conversão em reais
            total += m.converter(); 
        }
        return total;
    }
}
