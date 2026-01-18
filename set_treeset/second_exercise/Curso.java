package set_treeset.second_exercise;

import java.util.Set;

public class Curso implements Comparable<Curso> {
	@Override
	public int compareTo(Curso other) {
		return this.getName().compareTo(other.getName());
	}
	private String name;
	private Set<Student> students;
	
	public Curso(String name, Set<Student> students) {
		this.name = name;
		this.students = students;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getName() {
		return name;
	}

	public Set<Student> getStudents() {
		return students;
	}
}
