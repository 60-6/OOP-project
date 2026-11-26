import java.util.Scanner;

// ╭── person 1 ─────────────────────────────────────────────────────────────────────────────────────────╮

class Employee {

    private int id;
    private String name;
    protected double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        setSalary(salary);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setSalary(double salary) {
        if (salary >= 0) this.salary = salary;
        else System.out.println("salary can't be negative, set to 0");
    }

    public double getPay() {
        return salary;
    }

}

class Manager extends Employee {

    private double bonus;

    public Manager(int id, String name, double salary, double bonus) {
        super(id, name, salary);

        if (bonus >= 0) this.bonus = bonus;
        else System.out.println("bonus can't be negative, set to 0");
    }

    @Override
    public double getPay() {
        return salary + bonus;
    }

}

// ├── person 2 ─────────────────────────────────────────────────────────────────────────────────────────┤

public class Main {

    static Scanner in = new Scanner(System.in);   // reads what the user types

    // shows the list and the menu again and again until the user types 0
    public static void main(String[] args) {
        while (true) {
            list();
            System.out.print("\n1 add\n0 exit\n> ");

            // runs the case that matches the number typed
            switch (in.nextInt()) {
                case 1: add(); break;
                case 0: return;
                default: System.out.println("invalid choice");
            }
        }
    }

// ├── person 3 ─────────────────────────────────────────────────────────────────────────────────────────┤

    // the array has 10 slots, count is how many are filled
    static Employee[] staff = new Employee[10];
    static int count = 0;

    // polymorphism: getPay() runs Manager's version for managers and Employee's for the rest
    static void list() {
        System.out.println();
        if (count == 0) System.out.println("no employees yet");

        for (int i = 0; i < count; i++) {
            System.out.println(staff[i].getId() + "  " + staff[i].getName() + "  " + staff[i].getPay());
        }
    }

// ├── person 4 ─────────────────────────────────────────────────────────────────────────────────────────┤

    static void add() {
        if (count == staff.length) {
            System.out.println("list is full");
            return;
        }

        System.out.print("id: ");
        int id = in.nextInt();
        System.out.print("name: ");
        String name = in.next();
        System.out.print("salary: ");
        double salary = in.nextDouble();
        System.out.print("manager? (y/n): ");

        // a Manager can go in an Employee array because a Manager is an Employee
        if (in.next().equals("y")) {
            System.out.print("bonus: ");
            staff[count] = new Manager(id, name, salary, in.nextDouble());
        } else {
            staff[count] = new Employee(id, name, salary);
        }

        count++;   // one more slot is filled
    }

// ╰─────────────────────────────────────────────────────────────────────────────────────────────────────╯

}
