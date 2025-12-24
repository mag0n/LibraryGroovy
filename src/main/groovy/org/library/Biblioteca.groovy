package org.library

class Biblioteca {

    // atributos:
    List<Livro> livros
    List<Usuario> usuarios
    int livrosEmprestados

    // metodo construtor:
    Biblioteca() {
        this.livros = new ArrayList<>()
        this.usuarios = new ArrayList<>()
        this.livrosEmprestados = 0
    }

    // metodos da classe:

    void addLivro(Livro livro) {
        this.livros.add(livro)
    }

    void removerLivro(String titulo) {
        def l = buscarLivro(titulo)
        if (l != null) {
            this.livros.remove(l)
            println "Livro $l.titulo removido com sucesso!"
        } else {
            println "Livro nao encontrado!"
        }
    }

    void addUsuario(Usuario usuario) {
        this.usuarios.add(usuario)
    }

    void removerUsuario(String nome) {
        def u = buscarUsuario(nome)
        if (u != null) {
            this.usuarios.remove(u)
            println "Usuario $u.nome removido com sucesso!"
        } else {
            println "Usuario nao encontrado!"
        }
    }

    Livro buscarLivro(String tituloLivro) {
        for (Livro l: livros) {
            if (l.titulo.equals(tituloLivro)) {
                l
            } else {
                return null
            }
        }
    }

    Usuario buscarUsuario(String nomeUsuario) {
        for (Usuario u: usuarios) {
            if (u.nome.equals(nomeUsuario)) {
                u
            } else {
                return null
            }
        }
    }

    void listarLivros() {
        println "================================"
        println "       LISTANDO LIVROS "
        println "================================"
        livros.each { Livro l ->
            println l.toString()
        }
    }

    void listarUsuarios() {
        println "================================"
        println "       LISTANDO USUÁRIOS "
        println "================================"
        usuarios.each { Usuario u ->
            println u.toString()
        }
    }

    void emprestarLivro(Usuario u, Livro l) {
        if (l.disponivel) {
            u.addLivroUsuario(l)
            this.livrosEmprestados++
            l.disponivel = false
        } else {
            println "Livro indisponível!"
        }
    }

    void devolverLivro(Usuario u, Livro l) {
        l.disponivel = true
        u.removeLivroUsuario(l.titulo)
        println "O livro $l.titulo do usuario $u.nome foi devolvido com sucesso!"
    }
}
