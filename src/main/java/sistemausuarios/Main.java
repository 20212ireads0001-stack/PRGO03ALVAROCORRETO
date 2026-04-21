/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemausuarios;

/**
 *
 * @author USER
 */
public class Main {
    public static void main(String[] args){
        PerfilUsuario admin = new PerfilUsuario();
        admin.setId(01);
        admin.setDescricao("O barril");
      
        admin.adicionarPermissao("Deletar");
        admin.adicionarPermissao("Mover");
        
        Usuario user01 = new Usuario(003,"Breno","breno.barradinha@gmail.com");
        user01.setSenha("123");
        user01.setPerfil(admin);
        user01.setAtivo(true);
        user01.setUltimoLogin(java.time.LocalDateTime.now());
        System.out.println(admin);
        System.out.println(user01);        
        
    }
}
