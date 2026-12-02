package petshop.service;


public class ConsultaVeterinaria implements Servico {

    @Override
    public String getDescricao() {
        return "Consulta Veterinaria";
    }

    @Override
    public double getPreco() {
        return 120.0;
    }
}
