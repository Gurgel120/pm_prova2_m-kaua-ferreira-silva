package pm_prova2_m;

public class Carro extends Veiculo implements Avaliavel{
    
    private int quantidadePortas;

    public Carro(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, int quantidadePortas) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.quantidadePortas = quantidadePortas;
    } 
    
    @Override
    public boolean possuiSeguroEspecial() {
        // TODO Auto-generated method stub
        return false;
    }
    @Override
    public void avaliar(int nota) {
        System.out.println("Avaliando");
        
    }
    @Override
    public void exibirDetalhes() {
        System.out.println("Detalhes do veículo "+this.getModelo()
                            +"\n Placa: "+this.getPlaca()+
                            "\n Modelo: "+this.getModelo()
                            +"\n Ano de fabricação: "+this.getAnoFabricacao()
                            +"\n Valor Diaria: "+this.getValorDiaria()+
                            "\n Quilometragem: "+ this.getQuilometragem()
                            +"\n Status: "+this.getStatus()+
                        "Quantidade de Portas: "+getQuantidadePortas());
        
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }
}
