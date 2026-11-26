package pm_prova2_m;
import java.util.ArrayList;


public class AluguelBasico extends Aluguel {
    private ArrayList<Veiculo> veiculos;
    private boolean seguro;
    private boolean motoristaParticular;





    public ArrayList<Veiculo> getVeiculos() {
        return veiculos;
    }

    public AluguelBasico(String nomeCliente, int quantidadeDias, double valorTotal, StatusAluguel status) {
        super(nomeCliente, quantidadeDias, valorTotal, status);
        this.veiculos = new ArrayList<Veiculo>();
        this.seguro = false;
        this.motoristaParticular=false;
    }
    public boolean isMotoristaParticular() {
        return motoristaParticular;
    }

    public void setMotoristaParticular(boolean motoristaParticular) {
        this.motoristaParticular = motoristaParticular;
    }

    public boolean isSeguro() {
        return seguro;
    }

    public void setSeguro(boolean seguro) {
        this.seguro = seguro;
    }

    public void adicionarVeiculo(Veiculo veiculo){
        if(veiculo.getQuilometragem()>100){
            System.out.println("AÇÃO INDISPONÍVEL PARA PLANO ATUAL");
        }else{
            veiculos.add(veiculo);
        }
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
                            "Seguro especial: Não possui"+
                            "Motorista Particular: Não possui");
            }
            @Override
            public boolean possuiSeguroIncluso() {
                return seguro;
            }
    }
