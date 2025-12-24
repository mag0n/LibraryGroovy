package org.library

class Livro {

    // atributos:
    String titulo
    String autor
    String isbn
    boolean disponivel

    // metodos getters e setters nao precisam ser digitados bem como o metodo construtor.

    @Override
    String toString() {
        return "Livro { " +
                "\n, titulo = " + titulo + '\'' +
                "\n, autor = " + autor + '\'' +
                "\n, isbn = " + isbn + '\'' +
                "\n, disponivel = " + disponivel +
                '}';
    }
}
