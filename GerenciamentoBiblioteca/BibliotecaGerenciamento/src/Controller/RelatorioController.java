package Controller;
import Model.Livro;
import Model.Biblioteca;
import Model.RelatorioGeravel;

public class RelatorioController implements RelatorioGeravel {
    private Biblioteca biblioteca;

    public RelatorioController(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    @Override
    public String gerarRelatorio() {

        String relatorio = "\n============ RELATORIO =========\n";

        for(Livro livro : biblioteca.getLivros()){
            relatorio += livro + "\n";
        }
        return relatorio;
    }
}
