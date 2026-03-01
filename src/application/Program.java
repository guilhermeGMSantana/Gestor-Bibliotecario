package application;

import entities.Genero;
import entities.Livro;
import entities.Usuario;
import exceptions.BibliotecaException;
import services.BibliotecaServices;
import services.EmprestimoService;

import java.sql.SQLOutput;
import java.sql.Timestamp;
import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Locale.setDefault(Locale.US);

        BibliotecaServices bs = new BibliotecaServices();
        EmprestimoService em = new EmprestimoService();

        boolean executando = true;

        while (executando) {
            try {
                menuInicial();
                int opcao = sc.nextInt();
                sc.nextLine();

                switch (opcao) {
                    case 1:
                        menuLivro();
                        int opcaoLivro = sc.nextInt();
                        sc.nextLine();

                        switch (opcaoLivro) {
                            case 1:
                                cadastrarLivro(sc, bs);
                                break;
                            case 2:
                                for (Livro l : bs.listarLivros()) {
                                    System.out.println(l);
                                }
                                break;
                            case 3:
                                System.out.println(pesquisarLivro(sc, bs));
                                break;
                        }

                        break;
                    case 2:
                        menuUsuario();
                        int opcaoUsuario = sc.nextInt();
                        sc.nextLine();

                        switch (opcaoUsuario) {
                            case 1:
                                cadastrarUsuario(sc, bs);
                                break;
                            case 2:
                                for (Usuario u : bs.listarUsuarios()) {
                                    System.out.println(u);
                                }
                                break;
                            case 3:
                                editarUsuario(sc, bs);
                                break;
                            case 4:
                                System.out.println(pesquisarUsuario(sc, bs));
                                break;
                            case 5:
                                excluirUsuario(sc, bs);
                                break;
                        }
                        break;
                }
            } catch (BibliotecaException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Erro inesperado" + e.getMessage());
                sc.nextLine();
            }
        }

        sc.close();
    }

    public static void menuInicial() {
        System.out.println("\n-----GESTOR DE BIBLIOTECA-----");
        System.out.println("1)Aba Livros");
        System.out.println("2)Aba Usuários");
        System.out.println("3)Aba Empréstimos");
        System.out.println("0)Fechar Sistema");
    }

    public static void menuUsuario() {
        System.out.println("\n-----ABA USUÁRIOS-----");
        System.out.println("1)Cadastrar Usuário");
        System.out.println("2)Listar Usuários");
        System.out.println("3)Editar Dados do Usuário");
        System.out.println("4)Pesquisar Usuários");
        System.out.println("5)Excluir Usuário");
    }

    public static void menuLivro() {
        System.out.println("\n-----ABA LIVROS-----");
        System.out.println("1)Cadastrar Livro");
        System.out.println("2)Listar Livros");
        System.out.println("3)Pesquisar Livro");
    }

    public static void cadastrarUsuario(Scanner sc, BibliotecaServices bs) {
        System.out.println("\n-----CADASTRAR USUÁRIO-----");
        System.out.print("Nome: ");
        String nomeUsuario = sc.nextLine();
        System.out.print("E-mail: ");
        String emailUsuario = sc.nextLine();

        bs.cadastrarUsuario(nomeUsuario, emailUsuario);

        System.out.println("Usuário cadastrado com sucesso!");

    }

    public static void cadastrarLivro(Scanner sc, BibliotecaServices bs) {
        System.out.println("-----CADASTRAR LIVRO-----");
        System.out.print("Título: ");
        String titulo = sc.nextLine();
        System.out.print("Autor: ");
        String autor = sc.nextLine();
        System.out.print("Gênero: ");
        String generoStr = sc.next();
        System.out.print("Ano de Lançamento: ");
        int ano = sc.nextInt();
        System.out.print("Quantidade disponível: ");
        int quantidadeDisponivel = sc.nextInt();

        Genero genero = Genero.valueOf(generoStr);
        bs.cadastrarLivros(titulo, autor, genero, ano, quantidadeDisponivel);

        System.out.println("Livro cadastrado com sucesso!");

    }

    public static void editarUsuario(Scanner sc, BibliotecaServices bs) {
        System.out.println("-----EDITAR USUÁRIO-----");
        System.out.print("ID do usuário: ");
        int id = sc.nextInt();
        sc.nextLine();

        if (bs.buscarUsuarioPorId(id) != null) {
            System.out.println("Usuário Encontrado:");
            System.out.println(bs.buscarUsuarioPorId(id));
            System.out.println();
            System.out.print("Novo Nome (ENTER para manter): ");
            String nome = sc.nextLine();
            System.out.print("Novo e-mail (ENTER para manter): ");
            String email = sc.nextLine();

            bs.editarUsuario(id, nome, email);
        } else {
            System.out.println("Usuário não encontrado!");
        }
    }

    public static Usuario pesquisarUsuario(Scanner sc, BibliotecaServices bs) {
        System.out.println("-----PESQUISAR USUÁRIO-----");
        System.out.println("1)Por ID");
        System.out.println("2)Por nome");
        System.out.println("3)Por E-mail");
        int opcao = sc.nextInt();
        sc.nextLine();

        Usuario usuario = null;
        switch (opcao) {
            case 1:
                System.out.print("Informe o ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                usuario = bs.buscarUsuarioPorId(id);
                break;
            case 2:
                System.out.print("Informe o nome: ");
                String nome = sc.nextLine();
                usuario = bs.buscarUsuarioPorNome(nome);
                break;
        }

        return usuario;
    }

    public static Livro pesquisarLivro(Scanner sc, BibliotecaServices bs) {
        System.out.println("-----PESQUISAR LIVRO-----");
        System.out.println("1)Por ID");
        System.out.println("2)Por Título");
        System.out.println("3)Por Autor");
        int opcao = sc.nextInt();
        sc.nextLine();

        Livro livro = null;
        switch (opcao) {
            case 1:
                System.out.print("Informe o ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                livro = bs.buscarLivroPorId(id);
                break;
            case 2:
                System.out.print("Informe o título: ");
                String tituloLivro = sc.nextLine();
                livro = bs.buscarLivroPorTitulo(tituloLivro);
                break;
            case 3:
                System.out.print("Informe o autor: ");
                String autor = sc.nextLine();
                livro = bs.buscarLivroPorAutor(autor);
                break;
        }


        return livro;

    }

    public static void excluirUsuario(Scanner sc, BibliotecaServices bs) {
        System.out.println("-----EXCLUIR USUÁRIO-----");
        Usuario usuario = pesquisarUsuario(sc, bs);

        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }

        System.out.println("Usuário encontrado:");
        System.out.println(usuario);

        System.out.print("Confirma a exclusão? (s/n): ");
        String resp = sc.nextLine();

        if (resp.equalsIgnoreCase("s")) {
            bs.excluirUsuario(usuario.getId());
            System.out.println("Usuário excluído com sucesso.");
        } else {
            System.out.println("Exclusão cancelada.");
        }
    }
}
