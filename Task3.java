public class Task3 {
    public static void main(String[] args) {
        Company gameDev = new GameDevCompany();
        Company outsourcing = new OutsourcingCompany();

        Employee[] e1 = gameDev.getEmployees();
        for (Employee e : e1) e.doWork();

        System.out.println("---");

        Employee[] e2 = outsourcing.getEmployees();
        for (Employee e : e2) e.doWork();
    }
}

interface Employee {
    void doWork();
}

class Designer implements Employee {
    public void doWork() {
        System.out.println("Designer: designing characters and UI");
    }
}

class Programmer implements Employee {
    public void doWork() {
        System.out.println("Programmer: writing game logic");
    }
}

class Tester implements Employee {
    public void doWork() {
        System.out.println("Tester: testing game features");
    }
}

abstract class Company {
    public abstract Employee[] getEmployees();

    public void createSoftware() {
        System.out.println("Company: starting a new software project...");
    }
}

class GameDevCompany extends Company {
    public Employee[] getEmployees() {
        return new Employee[]{new Designer(), new Programmer(), new Tester()};
    }
}

class OutsourcingCompany extends Company {
    public Employee[] getEmployees() {
        return new Employee[]{new Programmer(), new Tester()};
    }
}
