public class Main {
    public static void main(String[] args) {
        Professor p1 = new Professor("José");
        Professor p2 = new Professor("Francisca");

        Turma t1 = new Turma("604");

        t1.setProfessor(p1);
        t1.resumo();

        t1.setProfessor(p2);
        t1.resumo();
    }
}
