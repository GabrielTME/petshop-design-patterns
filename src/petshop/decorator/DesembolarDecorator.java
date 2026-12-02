package petshop.decorator;

import petshop.service.Servico;

public class DesembolarDecorator extends AdicionalDecorator {

    public DesembolarDecorator(Servico servico) {
        super(servico);
    }

    @Override
    public String getDescricao() {
        return servico.getDescricao() + " + Desembaraçar Pelos";
    }

    @Override
    public double getPreco() {
        return servico.getPreco() + 22.0;
    }
}