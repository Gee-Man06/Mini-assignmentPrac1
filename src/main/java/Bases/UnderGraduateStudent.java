package Bases;

public class UnderGraduateStudent extends Student {
     private int creditHours;
     private int scholarshipAmount;

// ==== Builder constructor ====
    private UnderGraduateStudent(Builder builder){
        super(builder.studentId,builder.name,builder.email, builder.department);
        this.creditHours = builder.creditHours;
        this.scholarshipAmount = builder.scholarshipAmount;
    }
 @Override
    public double calculateTuition(){
        return creditHours * 500 - scholarshipAmount;
}

    @Override
    public String getStudentType() {
        return " Under Graduate Student";
    }

    @Override
    public String toString() {
        return super.toString() +
                "Credit Hours: " + creditHours + "\n" +
                "Scholarship Amount: " + scholarshipAmount + "\n" +
                "Tuition: " + calculateTuition() + "\n";
    }

    @Override
    public void displayStudentDetails(){
            System.out.println("=== Student Details ===");
            System.out.println("ID: " + getStudentId());
            System.out.println("Name: " + getName());
            System.out.println("Email: " + getEmail());
            System.out.println("Department: " + getDepartment());
            System.out.println("Credit Hours: " + creditHours);
            System.out.println("Scholarship Amount: " + scholarshipAmount);
            System.out.println("Type: " + getStudentType());
            System.out.println("Tuition: " + calculateTuition());
        }



    // === Builder Class ====
  public static class Builder{

//      ==== Optional =======
      private int creditHours;
      private int scholarshipAmount;

//      ==== Required ========
      private String studentId;
      private String name;
      private String email;
      private String department;

      public Builder studentId(String studentId){
          this.studentId = studentId;
          return this;
      }
      public Builder name(String name)
      {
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
      public Builder creditHours( int creditHours){
          this.creditHours = creditHours;
          return this;
      }
      public Builder scholarshipAmount(int scholarshipAmount){
          this.scholarshipAmount = scholarshipAmount;
          return this;
      }

      public UnderGraduateStudent build()
      { return new UnderGraduateStudent(this); }
  }

        }

//

