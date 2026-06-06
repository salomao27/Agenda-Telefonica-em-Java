import java.util.ArrayList;
import java.util.Objects;


public class Agenda {
    //OBJETIVO:
    //A Agenda tem uma lista de contatos
    //Essa lista pode guardar vários objetos Contato


    ArrayList<Contato> contatos; //Isso só cria uma variável que pode apontar para uma lista.

    public Agenda(){
        this.contatos = new ArrayList<>(); //ele inicializa com uma lista vazia
    }

    public void adicionarContato(String nome,String email, String telefone){
        Contato contato = new Contato(nome, email, telefone);

        contatos.add(contato);
    }


    public void listarContato(){
        for (int i = 0; i<contatos.size();i++){
            System.out.println(contatos.get(i).toString());
        }
    }

    public void buscarContatos(String nome){

        for(int i=0; i<contatos.size(); i++){
            if(contatos.get(i).nome.equalsIgnoreCase(nome)){
                System.out.println(contatos.get(i).telefone);
            }else{
                System.out.println("Contato não encontrado.");
            }
        }
    }

    public void removerContato(String nome){

        for(int i =0;i<contatos.size(); i++){
            if(contatos.get(i).nome.equalsIgnoreCase(nome)){
                contatos.remove(contatos.get(i));
            }else{
                System.out.println("Contato não encontrado.");
            }
        }
    }
    public void atualizarTelefone(String nome, String tel){


        for(int i =0;i<contatos.size(); i++){
            if(contatos.get(i).nome.equalsIgnoreCase(nome)) {
                contatos.get(i).telefone = tel;
            }
        }
    }



}
