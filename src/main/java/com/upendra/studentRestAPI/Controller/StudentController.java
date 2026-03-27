package com.upendra.studentRestAPI.Controller;

import com.upendra.studentRestAPI.Entity.Student;
import com.upendra.studentRestAPI.Repository.StudentRepository;
import org.hibernate.sql.Delete;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.net.URL;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    StudentRepository repo;
    //Get all the students
    // localhost:8080/student
    // @GetMapping("/students") we can use this type
    @GetMapping("/all")
    public List<Student> getAllStudents(){
        List<Student>students=repo.findAll();
        return students;
    }
    // localhost:8080/students/1

   //    @GetMapping("students/{id}")
    @GetMapping("/get/{id}")
    public Student getStudent(@PathVariable int id){
       Student student= repo.findById(id).get();

       return student;
    }
//    @PostMapping("students/add")
    @PostMapping("/add")
    @ResponseStatus(code = HttpStatus.CREATED)  // It will show just the http code change
    public Student createStudent(@RequestBody Student students){
        repo.save(students);
        return students;
    }
//    @PutMapping("students/update/{id}")
@PutMapping("/update/{id}")
public Student updateStudent(@PathVariable int id, @RequestBody Student updateStudent){
    Student student = repo.findById(id).orElse(null);

    if(student != null){
        student.setName(updateStudent.getName());
        student.setPercentage(updateStudent.getPercentage());
        student.setBranch(updateStudent.getBranch());
        repo.save(student);
    }

    return student;
}
//    @DeleteMapping("students/delete/{id}")
@DeleteMapping("/delete/{id}")
public void removeStudent(@PathVariable int id){
    repo.deleteById(id);
}


}
//URL
//Get all>
//Get/students/all
//
//Get by id>
//Get/students/get/101
//
//add
//Post/students/add
//
//update>
//Putt/students/updste/1
//
//Delete>
//Delete/students/delete/1

