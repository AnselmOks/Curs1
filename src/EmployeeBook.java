public class EmployeeBook {

    private Employee[] employeesList;

    public EmployeeBook() {
        employeesList = new Employee[10];
    }

    public void printBook() {
        for (Employee employee : employeesList) {
            if (employee != null) {
                System.out.println(employee.toString());
            }
        }
    }

    public double getAverageSalary() {
        double salarySum = 0;
        int employeesCount = 0;
        for (Employee employee : employeesList) {
            if (employee != null) {
                employeesCount++;
                salarySum += employee.getSalary();
            } else break;
        }
        if (employeesCount == 0)
            return 0;
        else
            return salarySum / employeesCount;
    }

    public void printTaxes(String method) {
        double curTax;
        double curSalary;
        for (Employee employee : employeesList) {
            if (employee == null) break;
            curSalary = employee.getSalary();
            curTax = 0;
            switch (method.toUpperCase()) {
                case "PROPORTIONAL": {
                    curTax = curSalary * 0.13;
                    break;
                }
                case "PROGRESSIVE": {
                    if (curSalary <= 150) {
                        curTax = curSalary * 0.13;
                    } else if (curSalary > 150 && curSalary <= 350) {
                        curTax = curSalary * 0.17;
                    } else {
                        curTax = curSalary * 0.21;
                    }
                    break;
                }
                default:
                    break;
            }
            System.out.printf("%s = %.2f", employee.getFullName(), curTax);
            System.out.println();
        }
    }

    public void indexSalary(int departmentId, int percent) {
        for (Employee employee : employeesList) {
            if (employee == null) break;
            if (employee.getIdDepartment() != departmentId) continue;
            employee.setSalary(employee.getSalary() + employee.getSalary() * (percent / 100d));
        }
    }

    public void printFirstEmployee(int departmentId, double salary) {
        int index = 1;
        for (Employee employee : employeesList) {
            if (employee == null) break;
            if (employee.getIdDepartment() != departmentId) {
                index++;
                continue;
            }
            if (employee.getSalary() > salary) {
                System.out.print("Номер " + index + " : ");
                employee.printShortInfo();
                break;
            }
            index++;
        }
    }

    public void printEmployeesBySalary(double salary, int employeeNumber) {
        int index = 0;
        int printedEmployees = 0;
        Employee employee;
        while (printedEmployees < employeeNumber) {
            employee = employeesList[index];
            if (employee == null) break;
            if (employee.getSalary() < salary) {
                System.out.println(employee.toString());
                printedEmployees++;
            }
            index++;
        }
    }

    public boolean checkIfEmployeeExist(Employee employee) {
        boolean result = false;
        for (Employee checkEmployee : employeesList) {
            if (checkEmployee == null) break;
            if (checkEmployee.equals(employee)) {
                result = true;
                break;
            }
        }
        return result;
    }

    public boolean addEmployee(Employee employee) {
        boolean result = false;
        for (int i = 0; i < employeesList.length; i++) {
            if (employeesList[i] == null) {
                employeesList[i] = employee;
                result = true;
                break;
            }
        }
        return result;
    }

    public Employee getEmployeeById(int id) {
        Employee employeeResult = null;
        for (Employee employee : employeesList) {
            if (employee == null) break;
            if (employee.getId() == id) {
                employeeResult = employee;
            }
        }
        return employeeResult;
    }

}
