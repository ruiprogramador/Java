package set_treeset.second_exercise;

public class Student extends Person implements Comparable<Student> {
    public Student(Integer code, String name) {
        super(code, name);
    }
    @Override
    public int compareTo(Student other) {
        return this.getCode().compareTo(other.getCode());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Student)) return false;
        Student other = (Student) obj;
        return getCode().equals(other.getCode());
    }

    @Override
    public int hashCode() {
        return getCode().hashCode();
    }
}