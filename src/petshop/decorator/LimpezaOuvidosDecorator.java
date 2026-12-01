package petshop.decorator;

import petshop.service.Servico;


public class LimpezaOuvidosDecorator extends AdicionalDecorator {

    public LimpezaOuvidosDecorator(Servico servico) {
        super(servico);
    }

    @Override
    public String getDescricao() {
        return servico.getDescricao() + " + Limpeza de Ouvidos";
    }

    @Override
    public double getPreco() {
        return servico.getPreco() + 18.0;
    }
}