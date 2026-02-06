package sfo;

public class Usuario {
    //atributos do ususario
    private int id;             //sera id normal ex:13458982
    private String nome;

    //construtores
    public Usuario(int id, String nome) {
        if(validarId(id) && validarNome(nome)){         //valida os dados antes de atribui-los    
        this.id = id;
        this.nome = nome;    
        }else{
            throw new IllegalArgumentException("os dados estao invalidos");
        }

    }

    //metodos para validar id e nome
    private boolean validarNome(String nome) {
        if(nome == null || nome.trim().isEmpty()){
            return false;
        }
        return true;
    }

    private boolean validarId(int id) {
        if(id < 10000000 || id > 99999999){
            return false;
        }
        return true;
    }

    //metodo para regitrar o usuario
    public void registrar(){
        System.out.println("Usuario " + this.nome + " registrado com sucesso.");
        return;
    }

    //metodo para retornar detalhes do iusuario
    public String getInformacoes(){
        return "id: " + this.id + ", nome: " + this.nome;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
