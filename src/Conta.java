public class Conta {
    String cpf;
    String numeroRepresentativo;
    float valor;
    float saldo;


    String especial;


    public double bonificacao(){
        double bonificacao;

        if (especial.equals("s")){

            bonificacao = saldo* 0.1;
        } else{
            bonificacao = saldo * 0.05;
        }
        return bonificacao;
    }

    public float saque(float valor){
       return saldo-=valor;
    }

    public float depositar(float valor){
        saldo+=valor;
        return saldo;
    }

    public void mostrar(){
        System.out.printf("CPF:"+ cpf + "%n");
        System.out.printf("Número representativo da conta:"+ numeroRepresentativo+ "%n");
        System.out.printf("Bonificação:" + bonificacao()+ "%n");
        System.out.printf("Saldo Atual:"+ saldo+ "%n");


    }


}
