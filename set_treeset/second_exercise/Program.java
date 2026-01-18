package set_treeset.second_exercise;

import java.util.Locale;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author rdam1
 */
public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        /**
         * TODO Second Exercise:
         * 2. Num portal de cursos online, cada utilizador possui um código único (número inteiro).
         * Cada instrutor do portal pode ter vários cursos associados a si, sendo que um mesmo
         * aluno pode se matricular em quantos cursos ele quiser.
         * Assim, o número total de alunos de um instrutor não é simplesmente a soma dos alunos 
         * de todos os cursos que ele possui, pois pode haver alunos repetidos 
         * (matriculados em mais de um curso).
         * 
         * O instrutor Alex possui três cursos (Java, Python e C#) e deseja saber o número total
         * de alunos únicos que ele possui.
         * 
         * O programa deve ler os alunos de cada curso, depois mostrar o total de alunos únicos 
         * do instrutor Alex e os códigos dos alunos em ordem crescente, conforme exemplo.
         * 
         * Exemplo:
         * Quantos alunos para o curso Java? 3
         *      Informe o código do aluno 1: 25
         *      Informe o código do aluno 2: 30
         *      Informe o código do aluno 3: 45
         * Quantos alunos para o curso Python? 2
         *      Informe o código do aluno 1: 30
         *      Informe o código do aluno 2: 60
         * Quantos alunos para o curso C#? 3
         *      Informe o código do aluno 1: 25
         *      Informe o código do aluno 2: 70
         *      Informe o código do aluno 3: 80
         * Total de alunos: 6
         * Códigos dos alunos:
         * 25 30 45 60 70 80
         */
        System.out.println("Informe o Instrutor do curso:");
        String instructorName = sc.nextLine();
        System.out.println("Informe o código do instrutor:");
        int instructorCode = sc.nextInt(); sc.nextLine();
        // Instructor instructor = new Instructor(instructorCode, instructorName, null);
        System.out.println("Quantos cursos esse instrutor possui?");
        int numberOfCourses = sc.nextInt(); sc.nextLine();
        Set<Curso> cursos = new TreeSet<>();
        Set<Student> allStudents = new TreeSet<>();
        // List<Curso> cursos = new ArrayList<>();
        // List<Student> allStudents = new ArrayList<>();
        for (int i = 0; i < numberOfCourses; i++) {
            Set<Student> courseStudents = new TreeSet<>();
            System.out.println("Informe o nome do curso " + (i + 1) + ":");
            String courseName = sc.nextLine();
            System.out.println("Quantos alunos para o curso " + courseName + "?");
            int numberOfStudents = sc.nextInt(); sc.nextLine();
            for (int j = 0; j < numberOfStudents; j++) {
                System.out.println("Informe o nome do aluno " + (j + 1) + ":");
                String studentName = sc.nextLine();
                System.out.println("Informe o código do aluno " + (j + 1) + ":");
                int studentCode = sc.nextInt(); sc.nextLine();
                Student student = new Student(studentCode, studentName);
                courseStudents.add(student);
            }
            Curso curso = new Curso(courseName, courseStudents);
            cursos.add(curso);
            allStudents.addAll(courseStudents);
        }
        Instructor instructor = new Instructor(instructorCode, instructorName, cursos);

        System.out.println("Total de alunos: " + allStudents.size());
        System.out.println("Códigos dos alunos:");
        for (Student student : allStudents) {
            System.out.println(student.getCode());
        }
    }
}
