package oop;

public class EmployeeDemo {

    public static void main(String[] args) {

        Employee[] employees = new Employee[5];

        employees[0] = new Employee("Ivan Ivanov", "Engineer",
                "ivan@mail.com", "111111", 30000, 30);

        employees[1] = new Employee("Petr Petrov", "Manager",
                "petr@mail.com", "222222", 50000, 45);

        employees[2] = new Employee("Sergey Sidorov", "QA",
                "sergey@mail.com", "333333", 40000, 41);

        employees[3] = new Employee("Anna Smirnova", "HR",
                "anna@mail.com", "444444", 35000, 38);

        employees[4] = new Employee("Olga Volkova", "Dev",
                "olga@mail.com", "555555", 60000, 50);

        System.out.println("Employees older than 40:");

        for (Employee e : employees) {
            if (e.age > 40) {
                e.printInfo();
            }
        }
    }
}