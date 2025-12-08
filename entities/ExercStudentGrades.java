package entities;

public class ExercStudentGrades {
	public String name;
	
	public double first_grade;
	public double second_grade;
	public double third_grade;
	
	public double max_first_grade = 30;
	public double max_second_grade = 35;
	public double max_third_grade = 35;
	
	public double valor_passar = 60.00;
	
	public double calcNotaFinal() {
		return this.first_grade + this.second_grade + this.third_grade;
	}
	
	public String toString() {
		String Saida = "Final Grade = " + String.format("%.2f", this.calcNotaFinal());
		
		if(
			this.calcNotaFinal() >= this.valor_passar
		) {
			Saida += "\n" + "PASS";		
		}else {
			Saida += "\nFAILED\n" + "MISSING " 
					+ String.format("%.2f", this.valor_passar - this.calcNotaFinal())
					+ " POINTS";
		}
		return Saida;
	}
}
