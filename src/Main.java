//Criar a classe Conta que possui o CPF do titular da conta, o
//n´umero representativo do banco e o saldo. Implementar m´etodo que retorna
//a bonifica¸c˜ao do correntista. A bonifica¸c˜ao ´e 10% do valor do saldo. Implementar m´etodos que realizam o saque de um valor e o dep´osito de um valor.
//Implementar m´etodo para mostrar os atributos.

//Modificar a classe e incluir um atributo que indica se o correntista ´e um cliente especial ou n˜ao. Refazer o m´etodo que retorna a bonifica¸c˜ao
//do correntista. A bonifica¸c˜ao ´e 10% do valor do saldo se o cliente for especial.
//Caso n˜ao seja, ´e de 5% do valor do saldo.


import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner prompt = new Scanner(System.in);
        Conta c = new Conta();
        System.out.println("Insira o seu CPF");
        c.cpf = prompt.nextLine();
        System.out.println("Insira o número representativo do banco");
        c.numeroRepresentativo = prompt.nextLine();
        System.out.println("Insira o seu saldo");
        c.saldo = prompt.nextFloat();
        System.out.println("Você é um cliente especial Digite 'S' ou 'N' ");
        c.especial=prompt.next();


        System.out.println("Insira um valor para saque: ");
        c.saque(prompt.nextFloat());

        System.out.println("Insira um valor para depósito: ");
        c.depositar(prompt.nextFloat());

        c.mostrar();






    }
}
