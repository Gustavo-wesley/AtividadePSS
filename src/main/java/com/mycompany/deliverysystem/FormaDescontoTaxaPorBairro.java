package com.mycompany.deliverysystem;

import java.util.Map;
import java.util.HashMap;

public class FormaDescontoTaxaPorBairro implements IFormaDescontoTaxaEntrega{

    private String bairroCliente;
    
    private Map<String, Double> bairrosComDesconto;
    
    public FormaDescontoTaxaPorBairro(){
        
        bairrosComDesconto = new HashMap<>();
        
        this.bairrosComDesconto.put("Centro", 2.00);
        this.bairrosComDesconto.put("Bela Vista", 3.00);
        this.bairrosComDesconto.put("Cidade Maravilhosa", 1.50);
    }

    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido) {
        if(seAplica(pedido))
        {
            bairroCliente = pedido.getCliente().getBairro();
            
            double valor = bairrosComDesconto.get(bairroCliente);
            return new CupomDescontoEntrega("Desconto por bairro", valor);
        }
        return null;
    }

    @Override
    public boolean seAplica(Pedido pedido) {
        bairroCliente = pedido.getCliente().getBairro();
        if((bairrosComDesconto.containsKey(bairroCliente)) && bairroCliente != null)
            return true;
        return false;
    }
    
    
}
