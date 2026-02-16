package Main;

import Bases.GraduateStudent;
import Bases.PartTimeStudent;
import Bases.Student;
import Bases.UnderGraduateStudent;

public class main {
    public static void main(String[] args){
        System.out.println("Ths is the main");
        UnderGraduateStudent underGrad = new UnderGraduateStudent.Builder()
                .studentId("241177049")
                .name("Jane Cody")
                .email("janecody@gmail.com")
                .department("ICT")
                .creditHours(67)
                .scholarshipAmount(1200)
                .build();

        GraduateStudent grad = new GraduateStudent.Builder()
                .studentId("2189759605")
                .name("Daren Maya")
                .email("datrenmaya@gmail.com")
                .department("Marketing")
                .researchAssistant(true)
                .stipend(5000)
                .build();

        PartTimeStudent part = new PartTimeStudent.Builder()
                .studentId("2656734563")
                .name("Frank Gallagher")
                .email("frankie@gmail.com")
                .department("Sales")
                .hoursWorked(34)
                .salary(30000)
                .build();


//        System.out.println(underGrad);
        underGrad.displayStudentDetails();
        System.out.println("======================================================================");
//        System.out.println(grad);
        grad.displayStudentDetails();
        System.out.println("======================================================================");
//        System.out.println(part);
        part .displayStudentDetails();
        System.out.println("======================================================================");

    }
}