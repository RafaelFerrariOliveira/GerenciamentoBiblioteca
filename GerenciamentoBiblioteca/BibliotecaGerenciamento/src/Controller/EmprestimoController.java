package Controller;

import java.time.LocalDate;
import java.util.List;

import Model.Biblioteca;
import Model.Usuario;
import Model.Livro;
import Model.Emprestimo;

public class EmprestimoController {
    private Biblioteca biblioteca;

    public EmprestimoController(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public void realizarEmprestimo(Usuario usuario, Livro livro, LocalDate dataPrevista){
        if(usuario.podeEmprestar()){
            int id = biblioteca.getEmprestimos().stream()
            .mapToInt(Emprestimo::getId)
            .max()
            .orElse(0) + 1;
            LocalDate dataEmprestimo = LocalDate.now();
            
            Emprestimo emprestimo = new Emprestimo(id, usuario, livro, dataEmprestimo, dataPrevista);

            livro.diminuirExemplar();

            biblioteca.adicionaEmprestimo(emprestimo);
        }
    }

    public void devolverLivro(Emprestimo emprestimo){
        emprestimo.finalizarEmprestimo();
    }

    public List<Emprestimo> listarAtrasos(){
        return biblioteca.getEmprestimos().stream()
        .filter(emprestimo -> emprestimo.calcularAtraso() > 0)
        .sorted((a, b) -> Long.compare(b.calcularAtraso(), a.calcularAtraso()))
        .toList();
    }
}