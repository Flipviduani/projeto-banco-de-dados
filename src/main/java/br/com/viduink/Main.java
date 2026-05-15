package br.com.viduink;

import java.util.Scanner;

public class Main {
    static void main() {

        var scanner = new Scanner(System.in);
        var cliente = new Cliente();

        System.out.print("Nome do cliente: ");
        cliente.nome = scanner.nextLine();

        System.out.print("CPF: ");
        cliente.cpf = scanner.nextLine();

        System.out.print("Logradouro: ");
        cliente.endereco.logradouro = scanner.nextLine();

        System.out.print("Número: ");
        cliente.endereco.numero = scanner.nextLine();

        System.out.print("Complemento: ");
        cliente.endereco.complemento = scanner.nextLine();

        System.out.print("Bairro: ");
        cliente.endereco.bairro = scanner.nextLine();

        System.out.print("Cidade: ");
        cliente.endereco.cidade = scanner.nextLine();

        System.out.print("UF: ");
        cliente.endereco.uf = scanner.nextLine();

        System.out.print("CEP: ");
        cliente.endereco.cep = scanner.nextLine();

        cliente.salvarDados();


    }
}
