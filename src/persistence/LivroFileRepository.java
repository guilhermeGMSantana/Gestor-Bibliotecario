package persistence;

import entities.Genero;
import entities.Livro;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LivroFileRepository {

    private static final String caminhoArquivo = "C:\\Users\\gui_m\\Documents\\DEV\\Gestor de Bibliotecas\\Arquivos\\livros.txt";

    public List<Livro> carregar() {
        List<Livro> livros = new ArrayList<>();
        Livro l = new Livro();

        File file = new File(caminhoArquivo);
        if (!file.exists()) return livros;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha = br.readLine();
            while (linha != null) {
                String[] partes = linha.split(";");
                int id = Integer.parseInt(partes[0]);
                String titulo = partes[1];
                String autor = partes[2];
                Genero genero = Genero.valueOf(partes[3]);
                int ano = Integer.parseInt(partes[4]);
                int quantidadeDisp = Integer.parseInt(partes[5]);

                livros.add(new Livro(id, titulo, autor, genero, ano, quantidadeDisp));
                linha = br.readLine();


            }
        } catch (IOException e) {
            throw new RuntimeException("Falha ao ler Livros", e);
        }

        return livros;
    }


    public void salvar(List<Livro> livros) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (Livro l : livros) {
                bw.write(l.getId() + ";" + l.getTitulo() + ";" + l.getAutor() + ";" + l.getGenero().name() + ";" + l.getAno() + ";" + l.getQuantidadeDisponivel());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar livro!", e);
        }
    }
}
