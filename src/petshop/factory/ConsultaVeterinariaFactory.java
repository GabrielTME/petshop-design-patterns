package petshop.factory;

import petshop.service.ConsultaVeterinaria;
import petshop.service.Servico;


public class ConsultaVeterinariaFactory extends ServicoFactory {

    @Override
    public Servico criarServico() {
        return new ConsultaVeterinaria();
    }
}
