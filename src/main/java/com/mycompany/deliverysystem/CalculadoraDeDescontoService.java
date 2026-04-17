package com.mycompany.deliverysystem;
import java.util.ArrayList;
import java.util.List;

public class CalculadoraDeDescontoService {

    public List<CupomDescontoEntrega> calcularDesconto(Pedido pedido)
    {
        List<CupomDescontoEntrega> cupons = new ArrayList<>();
        
        double descontoTotal = 0;
        
        List<IFormaDescontoTaxaEntrega> formasDeDesconto = new ArrayList<>();
        
        formasDeDesconto.add(new FormaDescontoTaxaPorBairro());
        formasDeDesconto.add(new FormaDescontoPorTaxaTipoCliente());
        formasDeDesconto.add(new FormaDescontoTipoItem());
        formasDeDesconto.add(new FormaDescontoValorPedido(200.0));
        
        for(IFormaDescontoTaxaEntrega Formadesconto : formasDeDesconto)
        {
            if(Formadesconto.seAplica(pedido))
            {
                CupomDescontoEntrega cupom = Formadesconto.calcularDesconto(pedido);
                
                if((cupom.getValorDesconto() + descontoTotal) <= 10)
                {
                    cupons.add(cupom);
                    
                    descontoTotal += cupom.getValorDesconto();
                }
            }
        }
        return cupons;
    }
}
