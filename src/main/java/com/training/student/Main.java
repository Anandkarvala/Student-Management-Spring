package com.training.student;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;
public class Main {
 public static void main(String[] args){
  try(AnnotationConfigApplicationContext context=new AnnotationConfigApplicationContext(AppConfig.class)){
   StudentService service=context.getBean(StudentService.class);
   System.out.println("===== ADD STUDENTS =====");
   service.registerStudent(new Student(1,"Rahul Sharma","rahul@gmail.com","Java",22));
   service.registerStudent(new Student(2,"Priya Reddy","priya@gmail.com","Python",21));
   service.registerStudent(new Student(3,"Amit Kumar","amit@gmail.com","Angular",23));
   System.out.println("\n===== LIST STUDENTS =====");service.displayStudents();
   System.out.println("\n===== SEARCH EXISTING AND MISSING =====");service.searchStudent(2);service.searchStudent(10);
   System.out.println("\n===== UPDATE STUDENT =====");service.updateStudent(new Student(2,"Priya Reddy","priya@gmail.com","Spring Framework",21));service.displayStudents();
   System.out.println("\n===== DELETE STUDENT =====");service.deleteStudent(3);service.displayStudents();
   System.out.println("\n===== VALIDATION TESTS =====");
   testInvalid(service,new Student(4,"A","valid@gmail.com","Java",20));
   testInvalid(service,new Student(4,"Kiran Kumar","kiran@gmail.com","Java",12));
   testInvalid(service,new Student(4,"Ravi Kumar","invalid-email","Python",22));
   testInvalid(service,new Student(1,"Suresh Kumar","suresh@gmail.com","Java",24));
   System.out.println("\n===== PROGRAM COMPLETED =====");
  }
 }
 private static void testInvalid(StudentService service,Student student){try{service.registerStudent(student);}catch(IllegalArgumentException e){System.out.println("Validation Error: "+e.getMessage());}}
}