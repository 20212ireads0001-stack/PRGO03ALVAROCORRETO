/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sistemausuarios;
import java.util.List;
import java.util.ArrayList;
/**
 *
 * @author USER
 */
public class PerfilUsuario {
    private int id;
    private String descricao;
    private List<String> permissoes;
    
    public PerfilUsuario(){
        this.permissoes = new ArrayList<>();
    }
    public void adicionarPermissao(String p){
        this.permissoes.add(p);
    }

    public List<String> getPermissoes() {
        return permissoes;
    }

    public void setPermissoes(List<String> permissoes) {
        this.permissoes = permissoes;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    /**
     *
     * @return
     */
    @Override
    public String toString() {
    return "Perfil: " + descricao + ", Permissões: " + permissoes;
}
}
