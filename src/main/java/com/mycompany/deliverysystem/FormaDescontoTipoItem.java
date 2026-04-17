package com.mycompany.deliverysystem;

import java.util.HashMap;
import java.util.Map;

public class FormaDescontoTipoItem implements IFormaDescontoTaxaEntrega {
    
    private Map<String, Double> descontosPorTipoItem;
    
    private double valorTotalDesconto = 0;
    
    public FormaDescontoTipoItem() {
        descontosPorTipoItem = new HashMap<>();
        
        this.descontosPorTipoItem.put("Alimentação", 5.0);
        this.descontosPorTipoItem.put("Educação", 2.0);
        this.descontosPorTipoItem.put("Lazer", 1.5);
    }
    
    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido) {
        boolean aplicouDesconto = false;
        if (seAplica(pedido)) {
            for (Item item : pedido.getItens()) {
                if (descontosPorTipoItem.containsKey(item.getTipo()) && item.getTipo() != null) {
                    
                    valorTotalDesconto += descontosPorTipoItem.get(item.getTipo());
                    aplicouDesconto = true;
                }
            }
            if(aplicouDesconto)
                return new CupomDescontoEntrega("Desconto por tipo item", valorTotalDesconto);
        }
        return null;
    }
    
    @Override
    public boolean seAplica(Pedido pedido) {
        
        for (Item item : pedido.getItens()) {
            if (descontosPorTipoItem.containsKey(item.getTipo()) && item.getTipo() != null) {
                return true;
            }
        }
        return false;
    }
}
