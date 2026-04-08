/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package FATORIALJAVA.Dominio;

/**
 *
 * @author USER
 */
public class FatorialCalc {
    private int valor;
    private int fatorial;
    private String formula;
    
    public void setValor (int n){
        valor = n;
        
        int fat = 1;
        String form = " ";
        
        for(int i = n; i>=1;i--){
            fat = fat * i;
            form = form + i;
            
            if( i > 1){
                form = form + "x";
                
            }
        }
        fatorial = fat;
        formula = form + " = " + fat;        
    }
    
    public int getFatorial() {
        return fatorial;
    }

    public String getFormula() {
        return formula;
    }    
    
}
