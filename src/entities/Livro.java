package entities;

public class Livro {

    private int id;
    private String titulo;
    private String autor;
    private Genero genero;
    private int ano;
    private int quantidadeDisponivel;

    public Livro(int id, String titulo, String autor, Genero genero, int ano, int quantidadeDisponivel) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.ano = ano;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public Livro() {

    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public void setQuantidadeDisponivel(int quatidadeDisponivel) {
        this.quantidadeDisponivel = quatidadeDisponivel;
    }

    @Override
    public String toString() {
        return  "\nid=" + id +
                "\ntitulo='" + titulo + '\'' +
                "\nautor='" + autor + '\'' +
                "\ngenero=" + genero +
                "\nano=" + ano +
                "\nquatidadeDisponivel=" + quantidadeDisponivel;
    }
}
