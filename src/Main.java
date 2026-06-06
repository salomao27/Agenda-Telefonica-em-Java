import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Agenda agenda = new Agenda();
        boolean sistemaLigado = true;
        Scanner scanner = new Scanner(System.in);




        while(sistemaLigado){
            String nome;
            String telefone;
            String email;


            System.out.println("===== AGENDA TELEFÔNICA =====");
            System.out.println("1- Adicionar contato\n2- Listar contatos\n3- Buscar contato\n4- Remover contato\n5- Atualizar telefone\n0- sair");
            int resposta = Integer.parseInt(scanner.nextLine());

            switch (resposta){
                case 1:
                        //Perguntei e salvei as variaveis
                        System.out.println("Digite o seu nome: ");
                        nome = scanner.nextLine();
                        System.out.println("Digite o seu telefone: ");
                        telefone = scanner.nextLine();
                        System.out.println("Digite o seu email: ");
                        email = scanner.nextLine();

                        agenda.adicionarContato(nome, telefone, email);
                    break;

                case 2:
                    agenda.listarContato();
                    break;
                case 3:
                    String busca = scanner.nextLine();
                    agenda.buscarContatos(busca);
                    break;
                case 4:
                    String remover = scanner.nextLine();
                    agenda.removerContato(remover);
                    break;
                case 5:
                    System.out.println("Deseja Atualizar o telefone de qual contato ?");
                    String usuario = scanner.nextLine();

                    System.out.println("Digite o novo telefone:");
                    String novoTelefone = scanner.nextLine();
                    agenda.atualizarTelefone(usuario, novoTelefone);
                    break;
                case 0:
                    System.out.println("Obrigado por usar o Sistema");
                    sistemaLigado = false;

                    break;
            }
        }
        scanner.close();


    }
}