package br.com.viduink;

import java.sql.DriverManager;
import java.util.UUID;

public class Cliente {

    //Atributos do cliente:
    public UUID id;
    public String nome;
    public String cpf;
    public Endereco endereco;

    //Método construtor:
    public Cliente() {
        id = UUID.randomUUID(); //gerando um ID para o cliente
        endereco = new Endereco(); //instanciando endereço

    }

    //Método p/ salvar dados do cliente no banco de dados
    public void salvarDados() {
        try {
            //abrir conexão c/ banco de dados
            var connection = DriverManager.getConnection("jdbc:postgresql://localhost:5433/bd-clientes", "coti", "Coti@2026");

            //Salvas os dados do clinete (tabela "clientes")
            var psCliente = connection.prepareStatement("insert into clientes(id, nome, cpf) values(?,?,?)");
            psCliente.setObject(1, id);
            psCliente.setString(2, nome);
            psCliente.setString(3, cpf);
            psCliente.execute();

            //Salvar os dados do endereço (tabela "endereços")
            var psEndereco = connection.prepareStatement("insert into enderecos(id, logradouro, numero, complemento, bairro, cidade, uf, cep, cliente_id) values(?,?,?,?,?,?,?,?,?)");
            psEndereco.setObject(1, endereco.id);
            psEndereco.setObject(2, endereco.logradouro);
            psEndereco.setObject(3, endereco.numero);
            psEndereco.setObject(4, endereco.complemento);
            psEndereco.setObject(5, endereco.bairro);
            psEndereco.setObject(6, endereco.cidade);
            psEndereco.setObject(7, endereco.uf);
            psEndereco.setObject(8, endereco.cep);
            psEndereco.setObject(9, id);
            psEndereco.execute();

            //Fechar a conexão do banco de dados
            connection.close();

            System.out.println("Dados gravados com sucesso!");


        } catch (Exception e) {
            System.out.println("\nFalha ao salvar os dados no banco.");
            System.out.println(e.getMessage());
        }

    }

}
