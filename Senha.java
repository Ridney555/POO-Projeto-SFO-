package sfo;

import javax.swing.JOptionPane;

public class Senha {
    private int id;
    private String categoria;   //ex: preferencial, normal
    private boolean senhaAtiva;   //se a senha ainda esta ativa ou ja foi atendida
    private int posicaoFila; 

    public Senha(int id, String categoria) {
        this.id = id;
        this.categoria = categoria;
        this.senhaAtiva = true;
        this.posicaoFila = -1;      //inicialmente a posicao na fila e desconhecida
    }

    //metodo para gerar senha e adicionar a fila do banco
   public void gerarSenha(Banco banco) {
    // Gera uma senha única
    String senha = this.categoria.substring(0, 1).toUpperCase() + String.format("%04d", banco.getFila().size() + 1);
    banco.adicionarSenha(senha); // Adiciona a senha à fila

    // Atualiza a posição na fila
    this.posicaoFila = banco.getFila().size();

    // Exibe a posição na fila e quantas pessoas estão na frente
    String mensagem = String.format("Sua senha: %s\nPosição na fila: %d\nPessoas na frente: %d",
    senha, 
    this.posicaoFila, 
    this.posicaoFila - 1);
    JOptionPane.showMessageDialog(null, mensagem);
}
  public void ativarSenha(){
    this.senhaAtiva = true;
  }

  //metodo para retornar se a senha esta ativa ou nao
  public boolean informarStatusSenha(){
    if(this.senhaAtiva){
        System.out.println("A senha " + this.id + " esta ativa.");
    }else{
        System.out.println("A senha " + this.id + " ja foi atendida.");
    }
    return senhaAtiva;
  }
 
}
