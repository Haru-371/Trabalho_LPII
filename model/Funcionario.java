package model;

public class Funcionario extends Pessoa{
    private String setor;
    public Funcionario(String matricula, String nome, String email, String senha, String cargo, String setor) {
        super(matricula, nome, email, senha, cargo);
        this.setor=setor;
    }

    //Getter
    public String getSetor(){
        return setor;
    }

    //Setter
    public void setSetor(String novoSetor){
        setor=novoSetor;
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.printf("%s\n", setor);
    }

    @Override
     public String toCSV() {
        return super.toCSV() +  ";;" + setor;
     }
}