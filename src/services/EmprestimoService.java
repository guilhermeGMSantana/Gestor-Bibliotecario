package services;

import entities.Emprestimo;
import entities.Livro;
import entities.Usuario;
import exceptions.BibliotecaException;

import java.util.ArrayList;
import java.util.List;

public class EmprestimoService {

    List<Emprestimo> emprestimos;

    public EmprestimoService() {
        this.emprestimos = new ArrayList<>();
    }

    public void realizarEmprestimo(Usuario usuario, Livro livro) {
        //validação de entrada
        if (usuario == null || livro == null) {
            throw new IllegalArgumentException("Usuário e Livro precisam ser informados!");
        }

        //verificar se o livro tem estoque
        if (livro.getQuantidadeDisponivel() <= 0) {
            throw new BibliotecaException("Livro sem estoque!");
        }

        // verificar se o usuário ja tem o livro
        boolean jaEmprestado = emprestimos.stream().anyMatch(e -> e.isAtivo() && e.getUsuario().equals(usuario) && e.getLivro().equals(livro));
        if (jaEmprestado) {
            throw new BibliotecaException("Usuário já possui esse livro emprestado");
        }

        //criar emprestimo
        Emprestimo emprestimo = new Emprestimo(livro, usuario);

        //atualiza o estoque
        livro.setQuantidadeDisponivel(livro.getQuantidadeDisponivel() - 1);

        //salvando o emprestimo
        emprestimos.add(emprestimo);
    }


}
