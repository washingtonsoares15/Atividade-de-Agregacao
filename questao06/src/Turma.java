public class Turma {
    public String codigo; 
    private Professor professor; 

    public Turma(String codigo) {
        this.codigo = codigo;
    }

    public void setProfessor(Professor t) {
        this.professor = t;
    }

    public void resumo() {
        if(professor != null) {
            System.out.println("Turma com o código: " + codigo + "Professor: " + professor.nome);
        } 
        else {
            System.out.println("Turma com o código" + codigo + "Professor não foi atribuído");
        }
    }
}