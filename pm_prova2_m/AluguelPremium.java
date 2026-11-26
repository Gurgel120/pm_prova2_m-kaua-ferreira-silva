package pm_prova2_m;
import java.util.ArrayList;


public class AluguelPremium extends Aluguel {
    private boolean seguro;
    private boolean motoristaParticular;
    private ArrayList<Veiculo> veiculos;





    public AluguelPremium(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
        this.seguro = true;
        this.motoristaParticular = false;
        this.veiculos = new ArrayList<Veiculo>();
    }

    public boolean isMotoristaParticular() {
        return motoristaParticular;
    }

    public void setMotoristaParticular(boolean motoristaParticular) {
        this.motoristaParticular = motoristaParticular;
    }


    public ArrayList<Veiculo> getVeiculos() {
        return veiculos;
    }

    public boolean isSeguro() {
        return seguro;
    }

    public void setSeguro(boolean seguro) {
        this.seguro = seguro;
    }
    

        public void adicionarVeiculo(Veiculo veiculo){
            veiculos.add(veiculo);
        }
    public void removerVeiculo(Veiculo veiculo){
        if(!veiculos.contains(veiculo)){
            System.out.println("ESSE VEÍCULO NÃO ESTÁ NO ALUGUEL");

        }else{
            veiculos.remove(veiculo);
        }
    }
        @Override
    public void exibirDetalhes() {
        System.out.println("DETALHES DO ALUGUEL"+"\n"+
                            "Cliente: "+this.getNomeCliente()+"\n"+
                            "Quantidade de dias: "+this.getQuantidadeDias()+
                            "\n"+"Valor Total: "+this.getValorTotal()+"\n"+
                            "Status: "+this.getStatus()+
                            "Seguro especial: Possui"+
                            "Motorista Particular: Não possui");
            }

            @Override
            public boolean possuiSeguroIncluso() {

                return seguro;
            }
}
