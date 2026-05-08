package pw3_solution;

class Employee {
    private String name;
    private double salary;

  Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }
  public double getSalary() { return salary; }
  public void setSalary(double salary) { this.salary = salary; }

   
  public String toString() {
      return "Name: " + name + ", Salary: " + salary;
    }
}

class Manager extends Employee {
    private double bonus;

  public Manager(String name, double salary, double bonus) {
        super(name, salary);
        this.bonus = bonus;
    }

  public double getTotalSalary() {
        return getSalary() + bonus;
    }

   
  public String toString() {
        return super.toString() + ", Bonus: " + bonus + ", Total Salary: " + getTotalSalary();
    }
}

 class TestEmployee {
  public static void main(String[] args) {
    Manager mng = new Manager("Diana", 5000.0, 1000.0);
     System.out.println(mng.toString());
    }
}
	