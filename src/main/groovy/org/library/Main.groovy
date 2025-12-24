package org.library

class Main {

    static int menu() {
        Scanner t = new Scanner(System.in)
        println " 1 - Adicionar livro"
        println " 2 - Remover livro"
        println " 3 - Listar livros"
        println " 4 - Emprestar livro"
        println " 5 - Devolver livro"
        println " 6 - Adicionar usuario"
        println " 7 - Remover usuario"
        println " 8 - Listar usuarios"
        println " 9 - Buscar usuario"
        println "10 - Buscar livro"
        println " 0 - Sair"
        def escolha = t.nextInt()
        escolha
    }

    static void logica() {
        Biblioteca biblio = new Biblioteca()
        Livro[] l = new Livro[5]
        Usuario[] u = new Usuario[5]

        Scanner tecl = new Scanner(System.in)
        String escolha
        int cont = 0
        switch (menu()) {
            case 1: // adicionar livro
                do {
                    cont++
                    println"Titulo: "
                    String t = tecl.next()
                    println"Autor: "
                    String a = tecl.next()
                    println"ISBN: "
                    String i = tecl.next()

                    l[cont] = new Livro(
                            titulo: t,
                            autor: a,
                            isbn: i)

                    biblio.addLivro(l[cont])
                    println("Deseja adicionar mais livros ? [S/n] ")
                    escolha = tecl.next()
                } while (escolha.equals("S"))
                break
            case 2: // remover livro
                println "Digite o titulo do livro que deseja remover --> "
                def tit = tecl.next()
                def ret = biblio.buscarLivro(tit)
                if (ret.titulo.equals(tit)) {
                    println "Livro encontrado, removendo..."
                    biblio.removerLivro(ret.titulo)
                } else {
                    println "Nao foi possivel remover, livro nao encontrado."
                }
                break
            case 3: // listar livros
                biblio.listarLivros()
                break
            case 4: // emprestar livro
                println "Digite o titulo do livro que sera emprestado: "
                String titEmprestado = tecl.next()
                println "Nome do usuario: "
                String usr = tecl.next()
                def liv = biblio.buscarLivro(titEmprestado)
                def usu = biblio.buscarUsuario(usr)
                biblio.emprestarLivro(usu, liv)
                break
            case 5: // devolver livro
                println "Identifique-se com nome: "
                String usuDevolver = tecl.next()
                println "Digite o titulo do livro que sera devolvido: "
                String titDevolver = tecl.next()
                def usu2 = biblio.buscarUsuario(usuDevolver)
                def liv2 = biblio.buscarLivro(titDevolver)
                biblio.devolverLivro(usu2, liv2)
                break
            case 6: // adicionar usuario
                do {
                    cont++
                    println "Nome: "
                    String nome = tecl.next()
                    println "E-mail: "
                    String email = tecl.next()
                    u[cont] = new Usuario(
                            nome: nome,
                            email: email)
                    biblio.addUsuario(u[cont])

                    print "Deseja cadastrar mais usuarios ? [S/n] "
                    escolha = tecl.next()
                } while(escolha.equals("S"))
                break
            case 7: // remover usuario
                println "Digite o nome do usuario: "
                String nome = tecl.next()
                Usuario usuario = biblio.buscarUsuario(nome)
                if (usuario != null) {
                    println "Removendo usuario $usuario.nome"
                    biblio.removerUsuario(usuario.nome)
                } else {
                    println "Usuario nao encontrado."
                }
                break
            case 8: // listar usuarios
                biblio.listarUsuarios()
                break
            case 9: // buscar usuario
                println "Digite o nome do usuario: "
                String nom = tecl.next()
                def user = biblio.buscarUsuario(nom)
                if (user != null) {
                    println "Usuario encontrado, listando informações..."
                    user.toString()
                } else {
                    println "Usuario nao encontrado."
                }
                break
            case 10: // buscar livro
                println "Digite o nome do livro: "
                String livr = tecl.next()
                def livr_ = biblio.buscarLivro(livr)
                if (livr_ != null) {
                    println "Livro encontrado, listando informações..."
                    livr_.toString()
                }
                break
            case 0:
                println("Saindo...")
                break
        }
    }

    static void main(String[] args) {

        do {
            logica()
        } while (menu() != 0)
    }
}

