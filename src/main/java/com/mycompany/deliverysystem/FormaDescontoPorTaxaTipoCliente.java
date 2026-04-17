package com.mycompany.deliverysystem;
import java.util.HashMap;
import java.util.Map;

public class FormaDescontoPorTaxaTipoCliente implements IFormaDescontoTaxaEntrega{

    private Map<String, Double> descontosPorTipoCliente;
    
    public FormaDescontoPorTaxaTipoCliente()
    {
        descontosPorTipoCliente = new HashMap<>();
        
        this.descontosPorTipoCliente.put("Ouro", 3.0);
        this.descontosPorTipoCliente.put("Prata", 2.0);
        this.descontosPorTipoCliente.put("Bronze", 1.0);
        
    }

    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido) {
        if(seAplica(pedido))
        {
            double valorDescontoCliente = descontosPorTipoCliente.get(pedido.getCliente().geTipo());
            
            return new CupomDescontoEntrega("Desconto por tipo cliente", valorDescontoCliente);
        }
        return null;
    }

    @Override
    public boolean seAplica(Pedido pedido) {
        
        if(descontosPorTipoCliente.containsKey(pedido.getCliente().geTipo()))
            return true;
        
        return false;
    }
    
    
}
