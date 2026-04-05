package model;

public class Docente extends Pessoa{
    public Docente(String matricula, String nome, String email, String senha, String cargo) {
        super(matricula, nome, email, senha, cargo);
    }

    @Override
    public void imprimir() {
        super.imprimir();
        System.out.printf("\n");
    }

     @Override
     public String toCSV() {
        return super.toCSV() +  ";;";
     }
}
