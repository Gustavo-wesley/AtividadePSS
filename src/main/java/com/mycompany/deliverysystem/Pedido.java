
package com.mycompany.deliverysystem;
import java.util.ArrayList;
import java.util.List;

    public class Pedido{
    
    private Double taxaEntrega = 10.00;
    
    
    //ATRIBUTOS NESCESSARIOS
    private int data;
    private Cliente cliente;
    private List<Item> itens = new ArrayList();
    private double valorTotalPedido;
    
    //atributo para correcao do problema
    private double valorBrutoPedido;
    
    public Pedido(int data, Cliente cliente)
    {
        this.data = data;
        this.cliente = cliente;
    }
    
    public void adicionarItem(Item item)
    {
        itens.add(item);
    }
    
    //metodo para a correcao do problema envolvendo loop com desconto
    public double getValorBrutoPedido()
    {
        valorBrutoPedido = 0.0;    
        for(Item item : itens)
        {
            valorBrutoPedido += item.getValorTotal();
        }
        return valorBrutoPedido;
    }
    
    public double getValorPedido()
    {
        valorTotalPedido = valorBrutoPedido;
        aplicarDesconto(getDescontoConcedido());
        
        
        for(var r : getCuponsDescontoEntrega())
        {
            System.out.println(r.getNomeMetodo()); 
            System.out.println(r.getValorDesconto());
        }
        System.out.println(getCuponsDescontoEntrega().size());
        
        return valorTotalPedido;
    }
    
    
    public Cliente getCliente()
    {
        return this.cliente;
    }
    
    public List<Item> getItens()
    {
        return this.itens;
    }
    
    public Double getTaxaEntrega()
    {
        return this.taxaEntrega;
    }
    
    //A IMPLEMENTAR
    public void aplicarDesconto(double desconto)
    {
        valorTotalPedido -= desconto;
    }
    
    public Double getDescontoConcedido()
    {
        //List<CupomDescontoEntrega> cupons = new ArrayList<>();
        double descontoTotal = 0;
        
        for(CupomDescontoEntrega cupom : getCuponsDescontoEntrega())
        {
            descontoTotal += cupom.getValorDesconto();
        }
        return descontoTotal;
    }
    
    public List<CupomDescontoEntrega> getCuponsDescontoEntrega()
    {
        CalculadoraDeDescontoService pegarCupons = new CalculadoraDeDescontoService();
        
        return pegarCupons.calcularDesconto(this);
    }
    
    //ToString
    @Override
    public String toString()
    {
        String stringItens = "";
        
        for(Item item : itens)
        {
            stringItens += item.toString();
        }
        
        stringItens += "\n";
        
        return "\n Taxa de Entrega: " + this.taxaEntrega + " Data: " + this.data +
                " \n ----- Cliente -----\n" + this.cliente + " \n Itens:" + stringItens
                + " Desconto: " + getDescontoConcedido() + " Valor total do pedido: " + getValorPedido();
    }
}
