package pm_prova2_m;

public class Moto extends Veiculo implements Inspecionavel{
    private String cilindrada;

    public String getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(String cilindrada) {
        this.cilindrada = cilindrada;
    }

    public Moto(String placa, String modelo, int anoFabricacao, double valorDiaria, double quilometragem,
            StatusVeiculo status, String cilindrada) {
        super(placa, modelo, anoFabricacao, valorDiaria, quilometragem, status);
        this.cilindrada = cilindrada;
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
                        "Cilindrada: "+this.getCilindrada());
        
    }

}
