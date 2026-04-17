package com.mycompany.deliverysystem;

public class Main {
    public static void main(String[] args)
    {
        Cliente cliente = new Cliente("Gustavo", "ferro", 1, "Guararem", "Centro", "Alegre");
        
        Pedido pedido = new Pedido(12, cliente);
        
        //itens
        Item item1 = new Item("Vassoura", 2, 20.0, "Ferramenta");
        Item item2 = new Item("Açúcar", 5, 13.0, "Alimentação");
        Item item3 = new Item("Boneco", 1, 30.0, "Lazer");
        
        pedido.adicionarItem(item1);
        pedido.adicionarItem(item2);
        pedido.adicionarItem(item3);
        
        System.out.println(pedido);
    }
}
