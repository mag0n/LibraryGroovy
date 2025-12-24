package org.library

class Usuario {

    // atributos:
    String nome
    String email
    List<Livro> livrosUsuario
    boolean possuiLivros

    // getters, setters e construct abolidos.

    // metodos da classe:

    Livro buscaLivroUsuario(String titulo) {
        for (Livro l: livrosUsuario) {
            if (l.titulo.equals(titulo)) {
                l
            }
        }
    }

    // metodo para atribuir um livro a um usuario
    void addLivroUsuario(Livro livro) {
        this.livrosUsuario.add(livro)
        livro.disponivel = false
        this.possuiLivros = true
    }

    // metodo para remover um livro da lista de livros do usuario
    void removeLivroUsuario(String tituloDoLivro) {
        def liv = buscaLivroUsuario(tituloDoLivro)
        if (liv != null) {
            this.livrosUsuario.remove(liv)
            liv.disponivel = true
            this.possuiLivros = false
        } else if (liv == null){
            println "O usuario $nome nao possui livros para serem removidos."
        } else {
            println "Livro nao encontrado."
        }
    }

    @Override
    String toString() {
        return "Usuario { " +
                "\n,nome = " + nome + '\'' +
                "\n, email = " + email + '\'' +
                "\n, livrosUsuario = " + livrosUsuario +
                "\n, possuiLivros = " + possuiLivros +
                '}';
    }
}
