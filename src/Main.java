public class Main {
    public static void main(String[] args) {

        EmployeeBook employeeBook = new EmployeeBook();

        System.out.println(employeeBook.addEmployee(new Employee("Абраменков Алексей Иванович", 1, 160)));
        System.out.println(employeeBook.addEmployee(new Employee("Агафонов Максим Львович", 1, 380)));
        System.out.println(employeeBook.addEmployee(new Employee("Барыкин Андрей Аркадьевич", 2, 120)));
        System.out.println(employeeBook.addEmployee(new Employee("Буркин Анатолий Ильич", 2, 300)));
        System.out.println(employeeBook.addEmployee(new Employee("Воропаев Федор Иванович", 2, 280)));
        System.out.println(employeeBook.addEmployee(new Employee("Воротников Антон Петрович", 3, 450)));
        System.out.println(employeeBook.addEmployee(new Employee("Лампартер Сергей Петрович", 3, 320)));
        System.out.println(employeeBook.addEmployee(new Employee("Морозов Андрей Алексеевич", 4, 80)));
        System.out.println(employeeBook.addEmployee(new Employee("Налимов Петр Андреевич", 4, 50)));
        System.out.println(employeeBook.addEmployee(new Employee("Сидоров Семен Семенович", 5, 185)));
        System.out.println(employeeBook.addEmployee(new Employee("Якушев Олег Павлович", 5, 220)));

        Employee empl = employeeBook.getEmployeeById(4);
        if (empl != null) empl.printShortInfo();

        employeeBook.printBook();

        double averageSalary = employeeBook.getAverageSalary();
        System.out.println("Средняя зарплата: " + averageSalary);
        System.out.println();

        System.out.println("PROPORTIONAL");
        employeeBook.printTaxes("PROPORTIONAL");
        System.out.println("PROGRESSIVE");
        employeeBook.printTaxes("PROGRESSIVE");
        System.out.println();

        employeeBook.indexSalary(4, 50);
        employeeBook.printBook();
        System.out.println();

        employeeBook.printFirstEmployee(2, 250);
        System.out.println();

        employeeBook.printEmployeesBySalary(300, 3);
        System.out.println();

        Employee checkEmployee = new Employee("Якушев Олег Павлович", 5, 320);
        System.out.println(employeeBook.checkIfEmployeeExist(checkEmployee));

    }
}