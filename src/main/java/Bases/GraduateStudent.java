package Bases;

public class GraduateStudent extends Student{
    private boolean researchAssistant;
    private int stipend;

//  ============== Builder Constructor =================
    private GraduateStudent(Builder builder){
        super(builder.studentId,builder.name,builder.email,builder.department);
        this.researchAssistant = builder.researchAssistant;
        this.stipend = builder.stipend;
    }

    @Override
    public double calculateTuition() {
        return stipend *500;
    }

    @Override
    public String getStudentType() {
        return "GRADUATE STUDENT";
    }

    @Override
    public String toString() {
        return super.toString() +
                "Research Assistant: " + researchAssistant + "\n" +
                "Stipend: " + stipend + "\n" +
                "Tuition: " + calculateTuition() + "\n";
    }

    @Override
    public void displayStudentDetails(){
        System.out.println("=== Student Details ===");
        System.out.println("ID: " + getStudentId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Department: " + getDepartment());
        System.out.println("researchAssistant: " + researchAssistant);
        System.out.println("stipend: " + stipend);
        System.out.println("Type: " + getStudentType());
        System.out.println("Tuition: " + calculateTuition());
    }
//  =========== Builder class =======
    public static class Builder{

    //  =========== Optional ============
    private boolean researchAssistant;
    private int stipend;

    //  =========== Required ============
    private String studentId;
    private String name;
    private  String email;
    private String department;


    public Builder studentId(String studentId){
        this.studentId = studentId;
        return this;
    }
    public Builder name( String name){
        this.name = name;
        return this;
    }
    public Builder email(String email){
        this.email = email;
        return this;
    }
    public Builder department(String department){
        this.department = department;
        return this;
    }
    public Builder researchAssistant(boolean researchAssistant) {
        this.researchAssistant = researchAssistant;
        return this;
    }
    public Builder stipend(int stipend){
        this.stipend = stipend;
        return  this;
    }
    public GraduateStudent build()
    { return new GraduateStudent(this); }
}
}
