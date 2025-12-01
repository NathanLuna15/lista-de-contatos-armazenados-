package br.com.nathan.contatos.repository;

import br.com.nathan.contatos.model.Contato;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ContatoRepository {

   public Contato contato;
   private Path arquivo = Paths.get("/Users/25205657/DS1T/contatos.csv");

   public void Gravar() {

       try {
           Files.writeString(arquivo,contato.SerialisarContato(), StandardOpenOption.APPEND);
           System.out.println("Contato " + contato.nome + " gravado com sucesso!");
       } catch (IOException erro) {
           erro.printStackTrace();
       }

   }

    public void ListarContatos() {
        try {
           List<String> contatos = Files.readAllLines(arquivo);

           int contador = 0;
           while (contador < contatos.size()) {
               String[] linha = contatos.get(contador).split(";");
               System.out.println("nome: " + linha[1]);
               System.out.println("email: " + linha[2]);
               System.out.println("telefone: " + linha[3]);
//               System.out.println(contatos.get(contador));
               contador++;
           }

        } catch (IOException erro) {
            erro.printStackTrace();
        }
    }

}
