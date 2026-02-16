package Bases;

public abstract class Student {
    protected String studentId;
    protected String name;
    protected String email;
    protected String department;
    // ========== Constructor ========

    public Student(String studentId, String name, String email, String department) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.department = department;
    }
    public String getStudentId() {
        return studentId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public abstract double calculateTuition();
    public abstract String getStudentType();
    public void displayStudentDetails(){
        System.out.println("=== Student Details ===");
        System.out.println("ID: " + getStudentId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Department: " + getDepartment());
        System.out.println("student type: " + getStudentType());

    }

    @Override
    public String toString() {
        return "=== Student ===\n" +
                "ID: " + studentId + "\n" +
                "Name: " + name + "\n" +
                "Email: " + email + "\n" +
                "Department: " + department + "\n" +
                "Type: " + getStudentType() + "\n";
    }



}
