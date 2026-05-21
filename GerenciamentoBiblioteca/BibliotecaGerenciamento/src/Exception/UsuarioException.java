package Exception;

public class UsuarioException extends Exception {
    public UsuarioException() {
        super("Usuário não encontrado");
    }
}