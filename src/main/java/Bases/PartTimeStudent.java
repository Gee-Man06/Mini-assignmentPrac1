package Bases;

public class PartTimeStudent extends Student {
    private int hoursWorked;
    private int salary;

    // ========== Builder constructor ========
    private PartTimeStudent(Builder builder){
        super(builder.studentId,builder.name,builder.email,builder.department);
        this.hoursWorked = builder.hoursWorked;
        this.salary = builder.salary;
    }
    @Override
    public double calculateTuition() {
        return salary * hoursWorked;
    }

    @Override
    public String getStudentType() {
        return "Part Time Student";
    }

    @Override
    public String toString() {
        return super.toString() +
                "Hours Worked: " + hoursWorked + "\n" +
                "Salary: " + salary + "\n" +
                "Tuition: " + calculateTuition() + "\n";
    }

    public int getHoursWorked() {
        return hoursWorked;
    }

    public int getSalary() {
        return salary;
    }
    @Override
    public void displayStudentDetails(){
        System.out.println("=== Student Details ===");
        System.out.println("ID: " + getStudentId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Department: " + getDepartment());
        System.out.println("Hours Worked: " + getHoursWorked());
        System.out.println("Salary: " + getSalary());
        System.out.println("Type: " + getStudentType());
        System.out.println("Tuition: " + calculateTuition());
    }



    // ========== Builder class ========
    public static class Builder{

//  ========= Optional ==========
    private int hoursWorked;
    private int salary;

//  ========= Required ===========

    private String studentId;
    private  String name;
    private String email;
    private  String department;


    public Builder studentId(String studentId){
        this.studentId = studentId;
        return this;
        }

     public Builder name(String name){
        this.name = name;
        return this;
     }

     public Builder email(String email){
        this.email = email;
        return this;
     }

    public Builder hoursWorked(int hoursWorked){
        this.hoursWorked = hoursWorked;
                return this;
    }

    public Builder department(String department){
        this.department = department;
        return this;
    }
    public Builder salary(int salary){
        this.salary = salary;
        return this;
    }
    public PartTimeStudent build()
    { return new PartTimeStudent(this);
    }
}}
