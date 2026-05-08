package pw3_solution;

 class Person {

   private String name;
   private int age;

  public Person(String name, int age) {
		        this.name = name;
		        this.age = age;
		    }

  public String getName() {
	  return name; }
  public void setName(String name) {
	  this.name = name; }
  public int getAge() {
	  return age; }
 
  public void setAge(int age) { 
	  this.age = age; }
  
 public String toString() {
   return "Name: " + name + ", Age: " + age;
		    }
		}

class Student extends Person {
   private double grade;

  public Student(String name, int age, double grade) {
		     super(name, age);
		     this.grade = grade;
		    }

		    public boolean isPassed() {
		        return grade >= 10;
		    }
		    
 public String toString() {
	return super.toString() + ", Grade: " + grade;
		    }
		}

 class TestStudent {
	 
	public static void main(String[] args) {
   Student std = new Student("Marina", 20, 14.5);
   
  System.out.println(std.toString());
 System.out.println("Passed: " + std.isPassed());
		    }
		}	 


