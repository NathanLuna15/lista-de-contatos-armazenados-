package br.com.nathan.contatos;

import br.com.nathan.contatos.model.Contato;
import br.com.nathan.contatos.repository.ContatoRepository;

import java.util.Scanner;

public class ContatosApp {
    public static void main(String[] args) {
        System.out.println("contatos");

        Scanner sc = new Scanner(System.in);

//        Contato c1 = new Contato();
//        System.out.print("Digite o nome do contato: ");
//        c1.nome = sc.nextLine();
//        System.out.print("Digite o email do contato: ");
//        c1.email = sc.nextLine();
//        System.out.print("Digite o telefone do contato: ");
//        c1.telefone = sc.nextLine();

        ContatoRepository cr = new ContatoRepository();
        cr.ListarContatos();
//        cr.contato = c1;
//        cr.Gravar();


    }
}
