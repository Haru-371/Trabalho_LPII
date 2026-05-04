package model;

public class Aluno extends Pessoa{
    private String turma;
    public Aluno(String matricula, String nome, String email, String senha, String cargo, String turma) {
        super(matricula, nome, email, senha, cargo);
        this.turma=turma;
    }

    //Getter
    public String getTurma(){
        return turma;
    }

    //Setter
    public void setTurma(String novaTurma){
        turma=novaTurma;
    }

     @Override
     public String toString() {
        return super.toString() +  ";" + turma + ";";
     }
}