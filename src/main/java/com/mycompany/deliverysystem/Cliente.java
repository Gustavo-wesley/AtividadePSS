
package com.mycompany.deliverysystem;

public class Cliente {
    private String nome;
    private String tipo;
    private double fidelidade;
    private String logradouro;
    private String bairro;
    private String cidade;
    
    public Cliente(String nome, String tipo, double fidelidade, String logradouro, String bairro, String cidade)
    {
        this.nome = nome;
        this.tipo = tipo;
        this.fidelidade = fidelidade;
        this.logradouro = logradouro;
        this.bairro = bairro;
        this.cidade = cidade;
    }
    
   //GETTERS
    public String getNome()
    {
        return this.nome;
    }
    
    public String geTipo()
    {
        return this.tipo;
    }
    
    public String getLogradouro()
    {
        return this.logradouro;
    }
    
    public String getBairro()
    {
        return this.bairro;
    }
    
    public String getCidade()
    {
        return this.cidade;
    }
    
    public void setFidelidade(double fidelidade)
    {
        this.fidelidade = fidelidade;
    }
    
    //TOString
    @Override
    public String toString()
    {
        return "\n Nome: " + this.nome + " Tipo: " + this.tipo + " Fidelidade: " + fidelidade + " Logradouro: "
                + " Bairro : " + this.bairro + " Cidade : " + this.cidade;
    }
}
