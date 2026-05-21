package Model;

public class Usuario extends Pessoa implements Pesquisavel {
    private boolean possuiAtraso;

    public Usuario(int id, String nome, String telefone, String endereco, String email) {
        super(id, nome, telefone, endereco, email);
        this.possuiAtraso = false;
    }

    public boolean isPossuiAtraso() { return possuiAtraso; }
    public void setPossuiAtraso(boolean possuiAtraso) { this.possuiAtraso = possuiAtraso; }

    public boolean podeEmprestar() {
        return !possuiAtraso;
    }

    @Override
    public String pesquisar(String termo) {
        if(getNome().toLowerCase().contains(termo.toLowerCase()) ||
        getEmail().toLowerCase().contains(termo.toLowerCase())) {
            return this.toString();
        }
        return null;
    }

    @Override
    public String toString() {
        return super.toString() + " | possuiAtraso: " + possuiAtraso;
    }
}