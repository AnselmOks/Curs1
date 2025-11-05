import java.util.Objects;

public class Employee {

    private static int idCounter;

    private String fullName;
    private int id;
    private int idDepartment;
    private double salary;

    public Employee(String fullName, int idDepartment, double salary) {
        id = idCounter++;
        this.fullName = fullName;
        this.idDepartment = idDepartment;
        this.salary = salary;
    }

    public String getFullName() {
        return fullName;
    }

    public int getId() {
        return id;
    }

    public int getIdDepartment() {
        return idDepartment;
    }

    public double getSalary() {
        return salary;
    }

    public void setIdDepartment(int idDepartment) {
        this.idDepartment = idDepartment;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Employee employee = (Employee) o;
        return salary == employee.salary;
    }

    @Override
    public String toString() {
        return "Сотрудник [id:" + id + ", ФИО:" + fullName + ", отдел:" + idDepartment +
                ", зарплата:" + salary + "]";

    }

    public void printShortInfo() {
        System.out.println("ФИО: " + fullName + ", зарплата: " + salary);
    }

}
