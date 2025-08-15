package employeemanagement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class EmployeeApp extends JFrame {
    private EmployeeService service;
    private JTable table;
    private DefaultTableModel tableModel;

    public EmployeeApp() {
        service = new EmployeeService();

        setTitle("Employee Management System");
        setSize(700, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Table
        tableModel = new DefaultTableModel(new String[]{"ID", "Name", "Department", "Salary"}, 0);
        table = new JTable(tableModel);
        loadTableData();
        add(new JScrollPane(table), BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add Employee");
        JButton updateBtn = new JButton("Update Employee");
        JButton deleteBtn = new JButton("Delete Employee");

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        add(buttonPanel, BorderLayout.SOUTH);

        // Add employee
        addBtn.addActionListener(e -> {
            JTextField idField = new JTextField();
            JTextField nameField = new JTextField();
            JTextField deptField = new JTextField();
            JTextField salaryField = new JTextField();
            Object[] fields = {
                    "ID:", idField,
                    "Name:", nameField,
                    "Department:", deptField,
                    "Salary:", salaryField
            };
            int option = JOptionPane.showConfirmDialog(null, fields, "Add Employee", JOptionPane.OK_CANCEL_OPTION);
            if (option == JOptionPane.OK_OPTION) {
                try {
                    int id = Integer.parseInt(idField.getText());
                    String name = nameField.getText();
                    String dept = deptField.getText();
                    double salary = Double.parseDouble(salaryField.getText());
                    service.addEmployee(new Employee(id, name, dept, salary));
                    loadTableData();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(null, "Invalid input!");
                }
            }
        });

        // Update employee
        updateBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                JTextField nameField = new JTextField((String) tableModel.getValueAt(selectedRow, 1));
                JTextField deptField = new JTextField((String) tableModel.getValueAt(selectedRow, 2));
                JTextField salaryField = new JTextField(String.valueOf(tableModel.getValueAt(selectedRow, 3)));
                Object[] fields = {
                        "Name:", nameField,
                        "Department:", deptField,
                        "Salary:", salaryField
                };
                int option = JOptionPane.showConfirmDialog(null, fields, "Update Employee", JOptionPane.OK_CANCEL_OPTION);
                if (option == JOptionPane.OK_OPTION) {
                    try {
                        String newName = nameField.getText();
                        String newDept = deptField.getText();
                        double newSalary = Double.parseDouble(salaryField.getText());
                        service.updateEmployee(id, newName, newDept, newSalary);
                        loadTableData();
                    } catch (Exception ex) {
                        JOptionPane.showMessageDialog(null, "Invalid input!");
                    }
                }
            } else {
                JOptionPane.showMessageDialog(null, "Select an employee to update!");
            }
        });

        // Delete employee
        deleteBtn.addActionListener(e -> {
            int selectedRow = table.getSelectedRow();
            if (selectedRow >= 0) {
                int id = (int) tableModel.getValueAt(selectedRow, 0);
                service.deleteEmployee(id);
                loadTableData();
            } else {
                JOptionPane.showMessageDialog(null, "Select an employee to delete!");
            }
        });
    }

    private void loadTableData() {
        tableModel.setRowCount(0);
        for (Employee emp : service.getAllEmployees()) {
            tableModel.addRow(new Object[]{emp.getId(), emp.getName(), emp.getDepartment(), emp.getSalary()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmployeeApp().setVisible(true));
    }
}
