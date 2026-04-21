/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BANCOJAVA.main;

public class BancoemJava {
    public static void main(String[] args) {
        ContaBanco p1 = new ContaBanco();
        p1.setNumConta(10);
        p1.setDono("Neymar");
        p1.abrirConta("CC");
        
        ContaBanco p2 = new ContaBanco();
        p2.setNumConta (33);
        p2.setDono ("Marciele");
        p2.abrirConta ("CP");
        
        p1.depositar(100);
        p2.depositar(200);
        p2.sacar(50);
        p1.estadoAtual();
        p2.estadoAtual();
        
        
    }
}