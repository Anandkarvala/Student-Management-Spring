package com.training.student.service;
import java.util.List;
import java.util.regex.Pattern;
import com.training.student.model.Student;
import com.training.student.repository.StudentRepository;
public class StudentService {
 private final StudentRepository repository;
 private static final Pattern EMAIL=Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$");
 public StudentService(StudentRepository repository){this.repository=repository;}
 private void validate(Student s){
  if(s==null)throw new IllegalArgumentException("Student cannot be null");
  if(s.getId()<=0)throw new IllegalArgumentException("Student ID must be positive");
  if(s.getFullName()==null||s.getFullName().trim().length()<2)throw new IllegalArgumentException("Name must contain at least 2 characters");
  if(s.getEmail()==null||!EMAIL.matcher(s.getEmail()).matches())throw new IllegalArgumentException("Invalid email address");
  if(s.getCourse()==null||s.getCourse().trim().isEmpty())throw new IllegalArgumentException("Course cannot be empty");
  if(s.getAge()<16||s.getAge()>100)throw new IllegalArgumentException("Age must be between 16 and 100");
  for(Student old:repository.findAll())if(old.getId()!=s.getId()&&old.getEmail().equalsIgnoreCase(s.getEmail()))throw new IllegalArgumentException("Email already exists");
 }
 public void registerStudent(Student s){validate(s);repository.save(s);System.out.println("Student registered successfully!");}
 public List<Student> listStudents(){return repository.findAll();}
 public void displayStudents(){List<Student> all=listStudents();if(all.isEmpty())System.out.println("No students found");else all.forEach(System.out::println);}
 public Student findStudent(int id){return repository.findById(id);}
 public void searchStudent(int id){Student s=findStudent(id);System.out.println(s==null?"Student not found with ID: "+id:"Student found: "+s);}
 public void updateStudent(Student s){validate(s);System.out.println(repository.update(s)?"Student updated successfully!":"Student not found");}
 public void deleteStudent(int id){System.out.println(repository.deleteById(id)?"Student deleted successfully!":"Student not found");}
}