package Model;

public class Livro {
    private int Id;
    private String titulo, autor,categoria;
    private int anoPublicacao;
    private int exemplaresDisponiveis;

    public Livro(int id, String titulo, String autor, String categoria, int anoPublicacao, int exemplaresDisponiveis) {
        Id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.anoPublicacao = anoPublicacao;
        this.exemplaresDisponiveis = exemplaresDisponiveis;
    }

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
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

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(int anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public int getExemplaresDisponiveis() {
        return exemplaresDisponiveis;
    }

    public void setExemplaresDisponiveis(int exemplaresDisponiveis) {
        this.exemplaresDisponiveis = exemplaresDisponiveis;
    }

    public void diminuirExemplar(){
        exemplaresDisponiveis--;
    }

    public void aumentarExemplar(){
        exemplaresDisponiveis++;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "Id=" + Id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", categoria='" + categoria + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                ", exemplaresDisponiveis=" + exemplaresDisponiveis +
                '}';
    }
}
