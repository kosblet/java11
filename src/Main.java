// Employee.java
class Employee {
    private String fullName;
    private int department;
    private int salary;
    private int id;

    private static int counter = 1;

    public Employee(String fullName, int department, int salary) {
        this.fullName = fullName;
        this.department = department;
        this.salary = salary;
        this.id = counter++;
    }

    public String getFullName() {
        return fullName;
    }

    public int getDepartment() {
        return department;
    }

    public int getSalary() {
        return salary;
    }

    public int getId() {
        return id;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Employee employee = (Employee) obj;
        return salary == employee.salary;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", ФИО: " + fullName + ", Отдел: " + department + ", Зарплата: " + salary;
    }

    public void printShortInfo() {
        System.out.println("ФИО: " + fullName + ", Зарплата: " + salary);
    }
}

// EmployeeBook.java
class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public void printAllEmployees() {
        for (Employee emp : employees) {
            if (emp != null) {
                System.out.println(emp.toString());
            }
        }
    }

    public double calculateAverageSalary() {
        int sum = 0;
        int count = 0;
        for (Employee emp : employees) {
            if (emp != null) {
                sum += emp.getSalary();
                count++;
            }
        }
        return count == 0 ? 0 : (double) sum / count;
    }

    public void printTaxes(String taxType) {
        for (Employee emp : employees) {
            if (emp != null) {
                double tax = 0;
                switch (taxType) {
                    case "PROPORTIONAL":
                        tax = emp.getSalary() * 0.13;
                        break;
                    case "PROGRESSIVE":
                        if (emp.getSalary() < 150) {
                            tax = emp.getSalary() * 0.13;
                        } else if (emp.getSalary() < 350) {
                            tax = emp.getSalary() * 0.17;
                        } else {
                            tax = emp.getSalary() * 0.21;
                        }
                        break;
                }
                System.out.println("Сотрудник: " + emp.getFullName() + ", Зарплата: " + emp.getSalary() + ", Налог: " + tax);
            }
        }
    }

    public void indexSalariesByDepartment(int department, double percentage) {
        for (Employee emp : employees) {
            if (emp != null) {
                if (emp.getDepartment() != department) {
                    continue;
                }
                int newSalary = (int) (emp.getSalary() * (1 + percentage / 100));
                emp.setSalary(newSalary);
            }
        }
    }

    public void findEmployeeInDepartmentWithSalary(int department, int salary) {
        for (int i = 0; i < employees.length; i++) {
            Employee emp = employees[i];
            if (emp != null && emp.getDepartment() == department && emp.getSalary() > salary) {
                System.out.println("Найден сотрудник под индексом " + i + ":");
                emp.printShortInfo();
                break;
            }
        }
    }

    public void findTopNEmployees(int wage, int employeeNumber) {
        int found = 0;
        int index = 0;
        while (found < employeeNumber && index < employees.length) {
            Employee emp = employees[index];
            if (emp != null && emp.getSalary() < wage) {
                emp.printShortInfo();
                found++;
                if (found == employeeNumber) {
                    break;
                }
            }
            index++;
        }
    }

    public boolean containsEmployee(Employee employee) {
        for (Employee emp : employees) {
            if (emp != null && emp.equals(employee)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(String fullName, int department, int salary) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = new Employee(fullName, department, salary);
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp != null && emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }
}

// Main.java
public class Main {
    public static void main(String[] args) {
        EmployeeBook book = new EmployeeBook();

        // Добавляем 11 сотрудников (последний должен вернуть false)
        System.out.println("Результат добавления 11 сотрудников:");
        System.out.println(book.addEmployee("Иванов Иван Иванович", 1, 100)); // true
        System.out.println(book.addEmployee("Петров Петр Петрович", 2, 200)); // true
        System.out.println(book.addEmployee("Сидоров Сидор Сидорович", 3, 150)); // true
        System.out.println(book.addEmployee("Козлов Алексей Михайлович", 1, 120)); // true
        System.out.println(book.addEmployee("Волков Дмитрий Сергеевич", 2, 250)); // true
        System.out.println(book.addEmployee("Морозова Елена Викторовна", 4, 300)); // true
        System.out.println(book.addEmployee("Смирнова Анна Александровна", 5, 180)); // true
        System.out.println(book.addEmployee("Попов Михаил Андреевич", 1, 110)); // true
        System.out.println(book.addEmployee("Лебедева Ольга Николаевна", 3, 220)); // true
        System.out.println(book.addEmployee("Новиков Сергей Владимирович", 5, 280)); // true
        System.out.println(book.addEmployee("Федорова Татьяна Игоревна", 4, 320)); // false - массив полон

        System.out.println("\n--- Все сотрудники ---");
        book.printAllEmployees();

        System.out.println("\n--- Средняя зарплата ---");
        System.out.println("Средняя зарплата: " + book.calculateAverageSalary());

        System.out.println("\n--- Налоги (PROPORTIONAL) ---");
        book.printTaxes("PROPORTIONAL");

        System.out.println("\n--- Налоги (PROGRESSIVE) ---");
        book.printTaxes("PROGRESSIVE");

        System.out.println("\n--- Индексация зарплат отдела 1 на 10% ---");
        book.indexSalariesByDepartment(1, 10);
        book.printAllEmployees();

        System.out.println("\n--- Поиск сотрудника в отделе 2 с зарплатой > 150 ---");
        book.findEmployeeInDepartmentWithSalary(2, 150);

        System.out.println("\n--- Первые 3 сотрудника с зарплатой < 200 ---");
        book.findTopNEmployees(200, 3);

        System.out.println("\n--- Проверка наличия сотрудника (по зарплате) ---");
        Employee testEmployee = new Employee("Тест", 1, 100);
        System.out.println("Сотрудник с зарплатой 100 существует: " + book.containsEmployee(testEmployee));

        System.out.println("\n--- Получение сотрудника по ID ---");
        Employee emp = book.getEmployeeById(1);
        if (emp != null) {
            System.out.println("Найден сотрудник: " + emp.getFullName());
        }
    }
}