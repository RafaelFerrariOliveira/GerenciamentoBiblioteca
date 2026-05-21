package Model;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Emprestimo {
    private int id;
    private Usuario usuario;
    private Livro livro;
    private LocalDate dataEmprestimo;
    private LocalDate dataPrevista;
    private LocalDate dataDevolucao;
    private boolean devolvido;
    
    public Emprestimo(int id, Usuario usuario, Livro livro, LocalDate dataEmprestimo, LocalDate dataPrevista) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevista = dataPrevista;
        this.dataDevolucao = null;
        this.devolvido = false;
    }

    public long calcularAtraso() {
        LocalDate hoje = LocalDate.now();
        LocalDate dataComparacao = dataDevolucao != null ? dataDevolucao : hoje;
        long dias = ChronoUnit.DAYS.between(dataPrevista, dataComparacao);
        return dias > 0 ? dias : 0;
    }

    public void finalizarEmprestimo(){
        dataDevolucao = LocalDate.now();
        devolvido = true;
        livro.aumentarExemplar();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public void setLivro(Livro livro) {
        this.livro = livro;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public void setDataEmprestimo(LocalDate dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public LocalDate getDataPrevista() {
        return dataPrevista;
    }

    public void setDataPrevista(LocalDate dataPrevista) {
        this.dataPrevista = dataPrevista;
    }

    public LocalDate getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(LocalDate dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public void setDevolvido(boolean devolvido) {
        this.devolvido = devolvido;
    }

    @Override
    public String toString() {
        return "Emprestimo [id=" + id + ", usuario=" + usuario + ", livro=" + livro + ", dataEmprestimo="
                + dataEmprestimo + ", dataPrevista=" + dataPrevista + ", dataDevolucao=" + dataDevolucao
                + ", devolvido=" + devolvido + "]";
    }
}