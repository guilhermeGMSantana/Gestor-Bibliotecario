package persistence;

import entities.Usuario;
import services.BibliotecaServices;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserFileRepository {

    private static final String caminhoArquivo = "C:\\Users\\gui_m\\Documents\\DEV\\Gestor de Bibliotecas\\Arquivos\\usuarios.txt";

    public List<Usuario> carregar() {
        List<Usuario> usuarios = new ArrayList<>();

        File file = new File(caminhoArquivo);
        if (!file.exists()) return usuarios;

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String linha = br.readLine();
            while (linha != null) {
                String[] partes = linha.split(";");
                int id = Integer.parseInt(partes[0]);
                String nome = partes[1];
                String email = partes[2];

                usuarios.add(new Usuario(id, nome, email));
                linha = br.readLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Falha ao ler usuário", e);
        }
        return usuarios;
    }
    public void salvar(List<Usuario> usuarios) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(caminhoArquivo))) {
            for (Usuario u : usuarios) {
                bw.write(u.getId() + ";" + u.getNome() + ";" + u.getEmail());
                bw.newLine();
            }
        } catch (IOException e) {
            throw new RuntimeException("Erro ao salvar usuários", e);
        }
    }

}
