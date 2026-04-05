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
    public void imprimir() {
        super.imprimir();
        System.out.printf("%-4s\n", turma);
    }

     @Override
     public String toCSV() {
        return super.toCSV() +  ";" + turma + ";";
     }
}