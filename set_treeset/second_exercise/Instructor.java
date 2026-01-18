package set_treeset.second_exercise;
import java.util.Set;

public class Instructor extends Person {

    private Set<Curso> cursos;

    public Instructor(Integer code, String name, Set<Curso> cursos) {
        super(code, name);
        this.cursos = cursos;
    }

    public Set<Curso> getCursos() {
        return cursos;
    }
}