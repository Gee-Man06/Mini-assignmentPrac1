In this source code i used these two principles:

  (i) **Single Responsibility Princples(SRP)**
  (ii) **Open/Closed Principles(OCP)**

<p><u>Single Responsibility Princples(SRP)</u></p>
  - Each class only sdoes one job
  - For instance, the UnderGraduateStudent, GraduateStudent, and PartTimeStudent, each of these classes focuses on their own calculateTuition logic and student details
  - The Builder classes only handles the creation of objects
  - This makes it easier to read, and change the code, for example, if i want to change the calculateTution logic for the PartTimeStudent, i can just change the overriden abstract  calculateTution method in the        PartTimeStudent class without making changes to other classes
  
<p><u>Open/Closed Principles(OCP)</u></p>
  - This principle means classes should be open for extension but closed for modification
  - For example in my source code, the abstract Student class defines the common structure methods( calculateTuition(), getStudentType(),
  - Then each subclass(UnderGraduateStudent, GraduateStudent, PartTimeStudent) extends the abtract Student class and overrides these methods each with their own behaviour
  - This means i can easily add another Student Type without changing the existing classes.

@Authour
Mangaliso Snothando 241177049

  
