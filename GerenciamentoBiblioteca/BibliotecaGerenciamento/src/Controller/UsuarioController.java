package Controller;

import Model.Biblioteca;
import Model.Usuario;

public class UsuarioController {
    private Biblioteca biblioteca;

    public UsuarioController(Biblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public void cadastrarUsuario(Usuario usuario){
        biblioteca.adicionarUsuario(usuario);
    }

    public Usuario buscarUsuario(int id) throws Exception{
        return biblioteca.buscarUsuario(id);
    }
}