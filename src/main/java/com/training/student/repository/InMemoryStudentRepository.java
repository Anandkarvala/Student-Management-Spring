package com.training.student.repository;
import java.util.ArrayList;
import java.util.List;
import com.training.student.model.Student;
public class InMemoryStudentRepository implements StudentRepository {
 private final List<Student> students=new ArrayList<>();
 public void save(Student student){if(findById(student.getId())!=null)throw new IllegalArgumentException("Student ID already exists");students.add(student);}
 public List<Student> findAll(){return new ArrayList<>(students);}
 public Student findById(int id){for(Student s:students)if(s.getId()==id)return s;return null;}
 public boolean update(Student student){for(int i=0;i<students.size();i++)if(students.get(i).getId()==student.getId()){students.set(i,student);return true;}return false;}
 public boolean deleteById(int id){return students.removeIf(s->s.getId()==id);}
}