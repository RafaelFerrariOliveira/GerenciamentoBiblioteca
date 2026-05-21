package Model;

import java.util.ArrayList;
import Exception.BibliotecaException;
import Exception.UsuarioException;

public class Biblioteca {
    private ArrayList<Livro> livros;
    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Emprestimo> emprestimos = new ArrayList<>();

    public ArrayList<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public Biblioteca(ArrayList<Livro> livros) {
        this.livros = livros;
    }

    public void adicionarLivro(Livro livro){
        livros.add(livro);
    }

    public Livro buscarPorId(int Id) throws BibliotecaException{
        for (Livro livro : livros){
            if (livro.getId() == Id){
                return livro;
            }
        }
        throw new BibliotecaException();
    }

    public void adicionarUsuario(Usuario usuario){
        usuarios.add(usuario);
    }

    public Usuario buscarUsuario (int id) throws UsuarioException{
        for(Usuario usuario : usuarios){
            if(usuario.getId() == id){
                return usuario;
            }
            }
        throw new UsuarioException();
    }

    public void adicionaEmprestimo(Emprestimo emprestimo){
        emprestimos.add(emprestimo);
    }

    public ArrayList<Livro> buscarPorTitulo(String titulo) throws BibliotecaException{
        ArrayList<Livro> encontrados = new ArrayList<>();

        for(Livro livro : livros){
            if (livro.getTitulo().toLowerCase().contains(titulo.toLowerCase())){
                encontrados.add(livro);
            }

        }
        if (encontrados.isEmpty()){
            throw new BibliotecaException();
        }
        return encontrados;
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public void setLivros(ArrayList<Livro> livros) {
        this.livros = livros;
    }

    @Override
    public String toString() {
        return "Biblioteca{" +
                "livros=" + livros +
                '}';
    }
}