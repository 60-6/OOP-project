import java.util.Scanner;

// ===== person 1 =====

class Employee {

    private int id;
    private String name;
    protected double salary;   // protected: Manager (the child class) can use it directly

    // constructor: runs on "new Employee(...)", "this" means the object's own field
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // getter: lets other classes read a private field
    public int getId() {
        return id;
    }

    // setter: lets other classes change a private field, but refuses negative values
    public void setSalary(double salary) {
        if (salary >= 0) this.salary = salary;
        else System.out.println("salary can't be negative");
    }

    public double getPay() {
        return salary;
    }

    public void print() {
        System.out.println(id + "  " + name + "  " + getPay());
    }

}

// Manager extends Employee: it gets everything Employee has, plus a bonus
class Manager extends Employee {

    private double bonus;

    public Manager(int id, String name, double salary, double bonus) {
        super(id, name, salary);   // runs Employee's constructor
        this.bonus = bonus;
    }

    // replaces Employee's getPay, so a manager's pay includes the bonus
    @Override
    public double getPay() {
        return salary + bonus;
    }

}

public class Main {

    static Scanner in = new Scanner(System.in);

// ===== person 2 =====

    // shows the menu again and again until the user types 0
    public static void main(String[] args) {
        while (true) {
            System.out.print("\n1 add\n2 list\n3 change salary\n0 exit\n> ");

            switch (in.nextInt()) {
                case 1: add(); break;
                case 2: list(); break;
                case 3: change(); break;
                case 0: return;
                default: System.out.println("invalid choice");
            }
        }
    }

// ===== person 3 =====

    // the array has 10 slots, count is how many are filled
    static Employee[] staff = new Employee[10];
    static int count = 0;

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

        // keeps asking until the salary isn't negative
        while (salary < 0) {
            System.out.print("can't be negative, again: ");
            salary = in.nextDouble();
        }

        System.out.print("manager? (y/n): ");

        // a Manager can go in an Employee array because a Manager is an Employee
        if (in.next().equals("y")) {
            System.out.print("bonus: ");
            staff[count] = new Manager(id, name, salary, in.nextDouble());
        } else {
            staff[count] = new Employee(id, name, salary);
        }

        count++;
    }

    // polymorphism: print() calls getPay(), and Java picks Manager's version for managers
    static void list() {
        for (int i = 0; i < count; i++) staff[i].print();
    }

// ===== person 4 =====

    // finds the employee with that id and changes their salary using the setter
    static void change() {
        System.out.print("id: ");
        int id = in.nextInt();

        for (int i = 0; i < count; i++) {
            if (staff[i].getId() == id) {
                System.out.print("new salary: ");
                staff[i].setSalary(in.nextDouble());
                return;
            }
        }

        System.out.println("not found");
    }

}
