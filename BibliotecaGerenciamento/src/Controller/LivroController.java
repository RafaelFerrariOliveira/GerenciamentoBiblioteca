package Controller;
import Model.Livro;
import Model.Biblioteca;
import Exception.BibliotecaException;

import java.util.ArrayList;

public class LivroController {
    private Biblioteca biblioteca;

    public LivroController(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public void cadastrarLivro(Livro livro){
        biblioteca.adicionarLivro(livro);
    }

    public ArrayList<Livro> listarLivros(){
        return biblioteca.getLivros();
    }

    public Livro buscarLivroPorId(int id) throws BibliotecaException {
        return biblioteca.buscarPorId(id);
    }

    public ArrayList<Livro> buscarLivroPorTitulo(String titulo) throws BibliotecaException {
        return biblioteca.buscarPorTitulo(
                titulo
        );
    }
}
