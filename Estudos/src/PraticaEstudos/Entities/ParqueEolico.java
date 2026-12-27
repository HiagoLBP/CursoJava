package PraticaEstudos.Entities;

import java.util.ArrayList;
import java.util.List;

public class ParqueEolico {

    private String nome;

    List<Turbina> turbinas = new ArrayList<>();

    public ParqueEolico(String nome) {
        this.nome = nome;
        this.turbinas = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Turbina> getTurbinas() {
        return turbinas;
    }

    public void  adicionarTurbina(Turbina t){
         this.turbinas.add(t);
    }

    public int contarFalhas(){
        int contador = 0;
        for (Turbina t : turbinas){
            if(t.getStatus().equals("FALHA")){
                contador++;
            }
        }
        return contador;
    }
}
