package model;

public class Pessoa{

    protected String matricula;
    protected String nome;
    protected String email;
    protected String senha;
    protected String cargo;
    
    public Pessoa(String matricula, String nome, String email, String senha, String cargo) {
        this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.cargo = cargo;
    }

    //Getters
    public String getMatricula(){
        return matricula;
    }
    public String getNome(){
        return nome;
    }
    public String getEmail(){
        return email;
    }
    public String getSenha(){
        return senha;
    }
    public String getCargo(){
        return cargo;
    }

    //Setters
    public void setMatricula(String novaMatricula){
        matricula=novaMatricula;
    }
    public void setNome(String novoNome){
        nome=novoNome;
    }
    public void setEmail(String novoEmail){
        email=novoEmail;
    }
    public void setSenha(String novaSenha){
        senha=novaSenha;
    }
    public void setCargo(String novoCargo){
        cargo=novoCargo;
    }

    public void imprimir() {
        System.out.printf("%-7s %-22s %-33s %-12s %-10s",matricula, nome, email, senha, cargo);
    }

    public String toCSV() {
        return matricula + ";" + nome + ";" + email + ";" + senha + ";" + cargo;
    }
}