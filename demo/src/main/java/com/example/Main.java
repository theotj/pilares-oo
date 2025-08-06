package com.example;

import java.util.ArrayList;
import java.util.List;

abstract class ItemBiblioteca {
    private String titulo;
    private String autor;
    private int anoPublicacao;
    private boolean disponivel;

    public ItemBiblioteca(String titulo, String autor, int anoPublicacao) {
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.disponivel = true;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnoPublicacao() { return anoPublicacao; }
    public boolean isDisponivel() { return disponivel; }
    protected void setDisponivel(boolean disponivel) { this.disponivel = disponivel; }

    public abstract String exibirDetalhes();

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }
}

class Livro extends ItemBiblioteca {
    private int edicao;

    public Livro(String titulo, String autor, int anoPublicacao, int edicao) {
        super(titulo, autor, anoPublicacao);
        this.edicao = edicao;
    }

    @Override
    public String exibirDetalhes() {
        return String.format(
            "LIVRO: %s (Autor: %s, Edição: %d, Ano: %d, Status: %s)",
            getTitulo(), getAutor(), edicao, getAnoPublicacao(),
            isDisponivel() ? "Disponível" : "Emprestado"
        );
    }

    public int getEdicao() {
        return edicao;
    }

    public void setEdicao(int edicao) {
        this.edicao = edicao;
    }
}

class Revista extends ItemBiblioteca {
    private int mesPublicacao;

    public Revista(String titulo, String autor, int anoPublicacao, int mesPublicacao) {
        super(titulo, autor, anoPublicacao);
        this.mesPublicacao = mesPublicacao;
    }

    @Override
    public String exibirDetalhes() {
        return String.format(
            "REVISTA: %s (Mês/Ano: %d/%d, Status: %s)",
            getTitulo(), mesPublicacao, getAnoPublicacao(),
            isDisponivel() ? "Disponível" : "Emprestado"
        );
    }

    public int getMesPublicacao() {
        return mesPublicacao;
    }

    public void setMesPublicacao(int mesPublicacao) {
        this.mesPublicacao = mesPublicacao;
    }
}

class Usuario {
    private String nome;
    private String CPF;
    private List<ItemBiblioteca> itensEmprestados;

    public Usuario(String nome, String CPF) {
        this.nome = nome;
        this.CPF = CPF;
        this.itensEmprestados = new ArrayList<>();
    }

    public void emprestarItem(ItemBiblioteca item) {
        if (item.isDisponivel()) {
            itensEmprestados.add(item);
            item.setDisponivel(false);
            System.out.printf("[EMPRÉSTIMO] %s pegou emprestado: %s\n", nome, item.getTitulo());
        } else {
            System.out.printf("[ERRO] %s já está emprestado!\n", item.getTitulo());
        }
    }

    public void devolverItem(ItemBiblioteca item) {
        if (itensEmprestados.remove(item)) {
            item.setDisponivel(true);
            System.out.printf("[DEVOLUÇÃO] %s devolveu: %s\n", nome, item.getTitulo());
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public List<ItemBiblioteca> getItensEmprestados() {
        return itensEmprestados;
    }

    public void setItensEmprestados(List<ItemBiblioteca> itensEmprestados) {
        this.itensEmprestados = itensEmprestados;
    }
}

public class Main {
    public static void main(String[] args) {
        Livro livro1 = new Livro("1984", "George Orwell", 1949, 1);
        Livro livro2 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1954, 2);
        Revista revista1 = new Revista("Veja", "Editora Abril", 2023, 5);

        Usuario usuario1 = new Usuario("João Silva", "111.222.333-44");
        Usuario usuario2 = new Usuario("Maria Oliveira", "555.666.777-88");

        System.out.println("----- OPERAÇÕES DA BIBLIOTECA -----");
        
        usuario1.emprestarItem(livro1);
        usuario2.emprestarItem(livro1);
        usuario2.emprestarItem(revista1);
        
        System.out.println("\n----- DETALHES DOS ITENS -----");
        System.out.println(livro1.exibirDetalhes());
        System.out.println(livro2.exibirDetalhes());
        System.out.println(revista1.exibirDetalhes());
        
        System.out.println("\n----- DEVOLUÇÕES -----");
        usuario1.devolverItem(livro1);
        usuario2.devolverItem(revista1);
        
        System.out.println("\n----- STATUS FINAL -----");
        System.out.println(livro1.exibirDetalhes());
        System.out.println(revista1.exibirDetalhes());
    }
}
