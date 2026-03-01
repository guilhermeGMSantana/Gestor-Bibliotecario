package services;

import entities.Genero;
import entities.Livro;
import entities.Usuario;
import exceptions.BibliotecaException;
import persistence.LivroFileRepository;
import persistence.UserFileRepository;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.util.ArrayList;
import java.util.List;

public class BibliotecaServices {

    private List<Livro> livros;
    private List<Usuario> usuarios;
    private LivroFileRepository repositorioLivro;
    private UserFileRepository repositorioUsuario;

    public BibliotecaServices() {
        repositorioLivro = new LivroFileRepository();
        repositorioUsuario = new UserFileRepository();
        usuarios = repositorioUsuario.carregar();
        livros = repositorioLivro.carregar();
    }

    public void cadastrarLivros(String titulo, String autor, Genero genero, int ano, int quantidadeDisponivel) {
        Livro livro = new Livro(gerarNovoIdLivro(), titulo, autor, genero, ano, quantidadeDisponivel);
        livros.add(livro);
        repositorioLivro.salvar(livros);
    }

    public List<Livro> listarLivros() {
        return livros;
    }

    public Livro buscarLivroPorTitulo(String titulo) {
        return livros.stream().filter(l -> l.getTitulo().equalsIgnoreCase(titulo)).findFirst().orElseThrow(() -> new BibliotecaException("Livro não encontrado!"));
    }

    public Livro buscarLivroPorAutor(String autor) {
        return livros.stream().filter(l -> l.getAutor().equalsIgnoreCase(autor)).findFirst().orElseThrow(() -> new BibliotecaException("Livro não encontrado!"));
    }

    public void cadastrarUsuario(String nome, String email) {
        Usuario usuario = new Usuario(gerarNovoId(), nome, email);
        usuarios.add(usuario);
        repositorioUsuario.salvar(usuarios);
    }

    public List<Usuario> listarUsuarios() {
        return usuarios;
    }

    public int gerarNovoId() {
        int maiorId = 0;

        for (Usuario u : usuarios) {
            if (u.getId() > maiorId) {
                maiorId = u.getId();
            }
        }
        return maiorId + 1;

    }

    public int gerarNovoIdLivro() {
        int maiorId = 0;

        for (Livro l : livros) {
            if (l.getId() > maiorId) {
                maiorId = l.getId();
            }
        }
        return maiorId + 1;

    }

    public Livro buscarLivroPorId(int id) {
        return livros.stream().filter(l -> l.getId() == id).findFirst().orElse(null);
    }

    public Usuario buscarUsuarioPorId(int id) {
        return usuarios.stream()
                .filter(u -> u.getId() == id).findFirst().orElse(null);
    }

       public Usuario buscarUsuarioPorNome(String nome) {
        return usuarios.stream().filter(u -> u.getNome().equalsIgnoreCase(nome)).findFirst().orElseThrow(() -> new BibliotecaException("Usuário não encontrado!"));
    }


    public void editarUsuario(int id, String novoNome, String novoEmail) {
        Usuario usuario = buscarUsuarioPorId(id);

        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }

        if (novoNome != null && !novoNome.isBlank()) {
            usuario.setNome(novoNome);
        }

        if (novoEmail != null && !novoEmail.isBlank()) {
            usuario.setEmail(novoEmail);
        }

        repositorioUsuario.salvar(usuarios);
    }

    public void excluirUsuario(int id) {
        Usuario usuario = buscarUsuarioPorId(id);

        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não encontrado");
        }

        usuarios.remove(usuario);
        repositorioUsuario.salvar(usuarios);
            }
    }
