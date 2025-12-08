package entities;

public class ExercVetorsNotesStudents {
	private String student;
	private double first_note;
	private double second_note;
	
	public ExercVetorsNotesStudents(String student, double first_note, double second_note) {
		this.student = student;
		this.first_note = first_note;
		this.second_note = second_note;
	}
	public String getStudent() {
		return student;
	}
	/*public void setStudent(String student) {
		this.student = student;
	}*/
	public double getFirst_note() {
		return first_note;
	}
	public void setFirst_note(double first_note) {
		this.first_note = first_note;
	}
	public double getSecond_note() {
		return second_note;
	}
	public void setSecond_note(double second_note) {
		this.second_note = second_note;
	}
	
	public String getStudentApproved() {
		return ( (this.first_note + this.second_note) / 2 ) >= 6.0 ? this.student : "";
	}
}
