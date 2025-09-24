
class EmployeeBase {
    public String name;
    public int id;
    double salary;

    void displayDetails() {
        name = "Raghav";
        id = 12;
        salary = 15000;
        System.out.println("Name = " + name + "\tId = " + id + "\tSalary = " + salary);
    }
}


class Manager extends EmployeeBase {
    int teamSize = 12;

    void displayDetails() {
        name = "Ram";
        id = 10;
        salary = 150000;
        System.out.println("Team Size = " + teamSize);
        System.out.println("Name = " + name + "\tId = " + id + "\tSalary = " + salary);
    }
}


class Developer extends EmployeeBase {
    String developerSkill = "JAVA";

    void displayDetails() {
        name = "Aman";
        id = 11;
        salary = 100000;
        System.out.println("Developer Skill = " + developerSkill);
        System.out.println("Name = " + name + "\tId = " + id + "\tSalary = " + salary);
    }
}


class Intern extends EmployeeBase {
    String developerSkill = "JAVA";
    int teamSize = 2;

    void displayDetails() {
        name = "Ravi";
        id = 20;
        salary = 20000;
        System.out.println("Team Size = " + teamSize);
        System.out.println("Developer Skill = " + developerSkill);
        System.out.println("Name = " + name + "\tId = " + id + "\tSalary = " + salary);
    }
}


public class Employee {
    public static void main(String[] args) {
        Manager m = new Manager();
        Developer d = new Developer();
        Intern i = new Intern();

        m.displayDetails();
        d.displayDetails();
        i.displayDetails();
    }
}
