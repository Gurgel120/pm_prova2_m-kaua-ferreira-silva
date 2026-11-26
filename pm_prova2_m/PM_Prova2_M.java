/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pm_prova2_m;
import java.util.ArrayList;

import java.util.Scanner;
/**
 *
 * @author glbra
 */
public class PM_Prova2_M {

    public void exibirVeiculosCadastrados(ArrayList<Veiculo> veiculosCadastrados){
        for (Veiculo veiculo : veiculosCadastrados) {
            veiculo.exibirDetalhes();
        }
    }

public void exibirAlugueisCadastrados(ArrayList<Aluguel> alugueis){
    for (Aluguel aluguel : alugueis) {
    aluguel.exibirDetalhes();
    }
}

public void exibirVeiculosDisponiveis(ArrayList<Veiculo>veiculosCadastrados){
    for (Veiculo veiculo : veiculosCadastrados) {
        if(veiculo.getStatus()==StatusVeiculo.DISPONIVEL){
            veiculo.exibirDetalhes();
        }else{
            System.out.println("VEICULO INDISPONIVEL");
        }
    }
}
public void avaliarObjeto(Object objeto,int nota){
    if(objeto instanceof Avaliavel){
        ((Avaliavel)objeto).avaliar(nota);

    }

}
public void realizarInspecao(Object objeto){
    if(objeto instanceof Inspecionavel){
        ((Inspecionavel)objeto).realizarInspecao();
    }
}
public void removerVeiculosEmManutencao(ArrayList<Veiculo> veiculos){
    for (Veiculo veiculo : veiculos) {
        if(veiculo.getStatus()==StatusVeiculo.MANUTENCAO){
            veiculos.remove(veiculo);
        }
    }
}

/**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    





    scanner.close();
        

    }
    
}
