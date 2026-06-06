public class Contato {
    String nome;
    String telefone;
    String email;

    public Contato(String nome, String telefone, String email){
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;

        System.out.println(this.nome + this.telefone +this.email);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + "\nTelefone: " + telefone + "\nEmail: " + email + "\n====================";
    }
}


