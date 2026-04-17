package com.mycompany.deliverysystem;

public class Item {
    private String nome;
    private int quantidade;
    private double valorUnitario;
    private String tipo;
    
    public Item(String nome, int quantidade, double valorUnitario, String tipo)
    {
        this.nome = nome;
        this.quantidade = quantidade;
        this.valorUnitario = valorUnitario;
        this.tipo = tipo;
    }
    
    //GETTERS
    public Double getValorTotal()
    {
        return (double)(valorUnitario * quantidade);
    }
    
    public String getTipo()
    {
        return this.tipo;
    }
    
    @Override
    public String toString()
    {
        return "\n nome: " + this.nome + " Quantidade: " + this.quantidade + " Valor Unidade: " + this.valorUnitario + " Tipo: " + this.tipo;
    }
}
