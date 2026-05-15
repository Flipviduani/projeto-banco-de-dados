package br.com.viduink;

import java.util.UUID;

public class Endereco {

    //Atributos:
    public UUID id;
    public String logradouro;
    public String numero;
    public String complemento;
    public String bairro;
    public String cidade;
    public String uf;
    public String cep;

    //Método construtor:
    public Endereco() {
        id = UUID.randomUUID();
    }
}
