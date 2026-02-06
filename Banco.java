package sfo;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private String nome;            
    private String localizacao;    //ex: a ilha, cidade e zona
    private List<String> fila;


    public Banco(String nome, String localizacao) {
        this.nome = nome;
        this.localizacao = localizacao;
        this.fila = new ArrayList<>();
    
    }

    public void adicionarSenha(String senha){           //adiciona uma senha a fila
        this.fila.add(senha);
    } 
    
    public void removerSenha() { //vai remover a primeria senha depois de atendida
        if (!fila.isEmpty()) {
            fila.remove(0);             //remove a primeira senha
        } else {
            System.out.println("A fila está vazia, não há senhas para remover.");
        }
    }

    public void listarSenhas(){
        for(String senha : this.fila){
            System.out.println(senha);
        }
    }

    public List<String> getFila(){
        return this.fila;
    }

    public String getNome() {
        return nome;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    
}
