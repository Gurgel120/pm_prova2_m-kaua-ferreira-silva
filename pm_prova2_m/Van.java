package pm_prova2_m;


public class Van extends Veiculo implements Avaliavel,Inspecionavel{
    private int quantidadeMaximaPassageiros;

    public int getQuantidadeMaximaPassageiros() {
        return quantidadeMaximaPassageiros;
    }

    public void setQuantidadeMaximaPassageiros(int quantidadeMaximaPassageiros) {
        this.quantidadeMaximaPassageiros = quantidadeMaximaPassageiros;
    }

    public Van(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, int quantidadeMaximaPassageiros) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.quantidadeMaximaPassageiros = quantidadeMaximaPassageiros;
    }

    @Override
    public void avaliar(int nota) {
        System.out.println("Avaliando");
        
    }

    @Override
    public void realizarInspecao() {
        System.out.println("Realizando inspeção");

    }

    @Override
    public boolean possuiSeguroEspecial() {
        // TODO Auto-generated method stub
        return false;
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
                        "Quantidade máxima de passageiros: "+this.getQuantidadeMaximaPassageiros());
        
    }



}
