package employeemanagement;

import java.io.*;
import java.util.*;

public class EmployeeService {
    private List<Employee> employees;
    private final String fileName = "employees.dat";

    public EmployeeService() {
        employees = new ArrayList<>();
        loadFromFile();
    }

    public void addEmployee(Employee emp) {
        employees.add(emp);
        saveToFile();
    }

    public void updateEmployee(int id, String newName, String newDept, double newSalary) {
        for (Employee emp : employees) {
            if (emp.getId() == id) {
                emp.setName(newName);
                emp.setDepartment(newDept);
                emp.setSalary(newSalary);
                saveToFile();
                break;
            }
        }
    }

    public void deleteEmployee(int id) {
        employees.removeIf(emp -> emp.getId() == id);
        saveToFile();
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(employees);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(fileName);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                employees = (List<Employee>) ois.readObject();
            } catch (IOException | ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
    }
}
