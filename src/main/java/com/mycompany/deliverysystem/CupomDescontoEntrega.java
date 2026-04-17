package com.mycompany.deliverysystem;

public class CupomDescontoEntrega {
    private String nomeMetodo;
    private Double valorDesconto;
    
    public CupomDescontoEntrega(String nomeMetodo, Double valorDesconto)
    {
        this.nomeMetodo = nomeMetodo;
        this.valorDesconto = valorDesconto;
    }
    
    //GETTERS
    public String getNomeMetodo()
    {
        return this.nomeMetodo;
    }
    
    public Double getValorDesconto()
    {
        return this.valorDesconto;
    }
    
    //TOString
    @Override
    public String toString()
    {
        return "\n Metodo: " + this.nomeMetodo + " ValorDesconto: " + this.valorDesconto;
    }
}
