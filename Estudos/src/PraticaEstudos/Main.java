package PraticaEstudos;

import PraticaEstudos.Entities.ParqueEolico;
import PraticaEstudos.Entities.Turbina;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        int n;
        System.out.println("Qual nome do parque?");

        String nome = sc.next();
        ParqueEolico parque = new ParqueEolico(nome);

        System.out.println("Quantidade de turbinas que serão cadastradas: ");
        n = sc.nextInt();

        for(int i = 0; i < n; i++){
            System.out.println("ID da turbina: ");
            String id = sc.next();
            System.out.println("Status da turbina: ");
            String status = sc.next();

            Turbina turbina = new Turbina(id, status);

            parque.adicionarTurbina(turbina);

        }

        System.out.println(parque.contarFalhas() + " Parque: " + parque.getNome());
    }
}
