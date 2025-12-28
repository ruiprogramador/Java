package comparable;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Program {

    public static void main(String[] args) {
        List<Employee> emp_list = new ArrayList<>();
        String path = "C:\\tmp\\in.txt";

        try (BufferedReader rd = new BufferedReader(new FileReader(path))) {
            String employeeCSV;
            while ((employeeCSV = rd.readLine()) != null) {
                String[] fields = employeeCSV.split(",");
                emp_list.add(new Employee(fields[0], Double.parseDouble(fields[1])));
            }
            Collections.sort(emp_list);
            for (Employee s : emp_list) {
                System.out.println(s.getName() + " - " + s.getSalary());
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
