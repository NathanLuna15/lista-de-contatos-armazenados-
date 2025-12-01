package br.com.nathan.contatos.model;

import java.util.UUID;

public class Contato {
    public String nome;
    public String email;
    public String telefone;
    public String  id = UUID.randomUUID().toString();

    public String SerialisarContato(){

        String contatoSerialisado = id + ";" + nome + ";" + email + ";" + telefone + "\n";

        return contatoSerialisado;


    }

}
