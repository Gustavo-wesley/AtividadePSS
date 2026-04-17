package com.mycompany.deliverysystem;

public class FormaDescontoValorPedido implements IFormaDescontoTaxaEntrega{

    private double limiteValorPedido;
    private static final double VALOR_DESCONTO = 5.0;
    
    public FormaDescontoValorPedido(double limiteValorPedido)
    {
        this.limiteValorPedido = limiteValorPedido;
    }
    
    @Override
    public CupomDescontoEntrega calcularDesconto(Pedido pedido) {
        
        if(seAplica(pedido))
        {
            return new CupomDescontoEntrega("Desconto por valor do pedido excedido", VALOR_DESCONTO);
        }
        return null;
    }

    @Override
    public boolean seAplica(Pedido pedido) {
        
        return pedido.getValorBrutoPedido() > this.limiteValorPedido;
    }

}
